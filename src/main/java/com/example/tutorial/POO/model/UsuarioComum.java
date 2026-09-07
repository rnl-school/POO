package com.example.tutorial.POO.model;

public class UsuarioComum extends Usuario {

    public UsuarioComum() {
        super();
    }

    public UsuarioComum(String nome, String email, String senha) {
        super(nome, email, senha);
    }

    public String getPerfil() {
        return "Usuário Comum";
    }
}