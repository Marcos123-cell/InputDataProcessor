package com.Marcos.InputDataProcessor.Domain;

public class Usuario {
    private final String nome;
    private final int idade;
    private final String email;
    private final String telefone;

    public Usuario(String nome, int idade, String email, String telefone) {
        this.nome = nome;
        this.idade = idade;
        this.email = email;
        this.telefone = telefone;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefone() {
        return telefone;
    }

    @Override
    public String toString() {
        return
                "\nNome: " + this.nome +
                "\nIdade: " + this.idade +
                "\nEmail: " + this.email +
                "\ntelefone: " + this.telefone;
    }
}
