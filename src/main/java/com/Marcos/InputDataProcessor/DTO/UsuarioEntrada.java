package com.Marcos.InputDataProcessor.DTO;

public record UsuarioEntrada(String nome,
                             String idade,
                             String email,
                             String telefone) {

    public UsuarioEntrada(String nome, String idade, String email, String telefone) {
        this.nome = nome;
        this.idade = idade;
        this.email = email;
        this.telefone = telefone;
    }


}
