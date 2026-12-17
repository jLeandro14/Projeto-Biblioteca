package com.Leandro.ProjetoBiblioteca.Model;

public class User {

    private int id;
    private String usuario;
    private String password;

    public User(String usuario, String password) {
        this.usuario = usuario;
        this.password = password;
    }

    public String usuario() {
        return usuario;
    }

    public String password() {
        return password;
    }

    public int id() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}

