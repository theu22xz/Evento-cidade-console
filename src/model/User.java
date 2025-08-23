package model;

public class User {
    private int id;
    private String nome;
    private String email;
    private String cidade;

    public User(int id, String nome, String email, String cidade) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.cidade = cidade;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getCidade() {
        return cidade;
    }

    public String toString() {
        return nome + " (" + email + ") - " + cidade;
    }
}
