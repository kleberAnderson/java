package social;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class RedeSocialControl {
    private ObservableList<RedeSocial> lista = FXCollections.observableArrayList();

    private StringProperty nome = new SimpleStringProperty("");
    private StringProperty userName = new SimpleStringProperty("");
    private StringProperty bio = new SimpleStringProperty("");

    public RedeSocial toEntity() {
        RedeSocial redeSocial = new RedeSocial();
        redeSocial.setNome(nome.get());
        redeSocial.setUserName(userName.get());
        redeSocial.setBio(bio.get());
        return redeSocial;
    }

    public void fromEntity(RedeSocial redeSocial){
        if (redeSocial != null) {
            nome.set(redeSocial.getNome());
            userName.set(redeSocial.getUserName());
            bio.set(redeSocial.getBio());
        }
    }

    public void salvar() {
        lista.add(toEntity());
    }

    public void pesquisar(){
        for(RedeSocial redeSocial : lista){
            if (redeSocial.getNome().contains(nome.get() )){
                fromEntity(redeSocial);
                break;
            }
        }
    }

    public StringProperty nomeProperty(){
        return nome;
    }

    public StringProperty userNameProperty(){
        return userName;
    }

    public StringProperty bioProperty(){
        return bio;
    }

    public ObservableList<RedeSocial> getLista() {
        return lista;
    }
}
