package social;

import javafx.application.Application;
import javafx.beans.binding.Bindings;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class RedeSocialView extends Application {
    private RedeSocialControl control = new RedeSocialControl();
    private TableView<RedeSocial> tableView = new TableView<>();


    @Override
    public void start(Stage stage) throws Exception {
        BorderPane panPrincipal = new BorderPane();
        GridPane panForm = new GridPane();
        Scene scn = new Scene(panPrincipal, 400, 300);

        TextField txtNome = new TextField();
        TextField txtUserName = new TextField();
        TextField txtBio = new TextField();

        Bindings.bindBidirectional(txtNome.textProperty(), control.nomeProperty());
        Bindings.bindBidirectional(txtUserName.textProperty(), control.userNameProperty());
        Bindings.bindBidirectional(txtBio.textProperty(), control.bioProperty());

        tableView.setItems(control.getLista());

        TableColumn<RedeSocial, String> colNome = new TableColumn<>("Nome");
        colNome.setCellValueFactory(
                item -> new ReadOnlyStringWrapper(item.getValue().getNome())
        );

        TableColumn<RedeSocial, String> colUserName = new TableColumn<>("UserName");
        colUserName.setCellValueFactory(
                item -> new ReadOnlyStringWrapper(item.getValue().getUserName())
        );

        TableColumn<RedeSocial, String> colBio = new TableColumn<>("Bio");
        colBio.setCellValueFactory(
                item -> new ReadOnlyStringWrapper(item.getValue().getBio())
        );

        tableView.getSelectionModel().selectedItemProperty().addListener(
                (obj, antigo, novo) -> control.fromEntity(novo)
        );

        tableView.getColumns().add(colNome);
        tableView.getColumns().add(colUserName);
        tableView.getColumns().add(colBio);

        panPrincipal.setCenter(tableView);

        panForm.add(new Label("Nome: "), 0, 0);
        panForm.add(txtNome, 1, 0);
        panForm.add(new Label("Username: "), 0, 1);
        panForm.add(txtUserName, 1, 1);
        panForm.add(new Label("Bio: "), 0, 2);
        panForm.add(txtBio, 1, 2);

        Button btnSalvar = new Button("Salvar");
        btnSalvar.setOnAction(e -> control.salvar());
        Button btnPesquisar = new Button("Pesquisar");
        btnPesquisar.setOnAction(e -> control.pesquisar());

        VBox panSuperior = new VBox();
        HBox panBotoes = new HBox();
        panBotoes.getChildren().addAll(btnSalvar, btnPesquisar);
        panPrincipal.setBottom(panBotoes);
        panSuperior.getChildren().addAll(panForm, panBotoes);
        panPrincipal.setTop(panSuperior);

        stage.setScene(scn);
        stage.setTitle("Rede Social");
        stage.show();
    }

    public static void main(String[] args) {
        Application.launch(RedeSocialView.class, args);
    }
}