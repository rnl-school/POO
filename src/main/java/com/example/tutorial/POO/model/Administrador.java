package com.example.tutorial.POO.model;

public class Administrador extends Usuario {

    public Administrador() {
        super();
    }

    public Administrador(String nome, String email, String senha) {
        super(nome, email, senha);
    }

    public String getPerfil() {
        return "Administrador";
    }
}