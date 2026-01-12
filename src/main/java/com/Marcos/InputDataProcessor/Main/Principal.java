package com.Marcos.InputDataProcessor.Main;

import com.Marcos.InputDataProcessor.DTO.UsuarioEntrada;
import com.Marcos.InputDataProcessor.Domain.Usuario;
import com.Marcos.InputDataProcessor.Service.UsuarioService;

import java.util.Scanner;

public class Principal {
    Scanner sc = new Scanner(System.in);
    UsuarioService userService = new UsuarioService();

    public void gerarMain() {
        System.out.println("""
                Vamos criar seu Usuario, mas antes🚨🚨
                
                LEIA COM ATENÇÃO AS REGRAS ABAIXO⚠️⚠️!
                
                1 - Seu nome deve conter, ou nome e sobrenome, ou nome e segundo nome👤.
                2 - Você deve ter no minimo 12 anos de idade, e só deve conter numeros🚫.
                3 - para criar sua conta precisamos OU do seu email OU do seu telefone(pode ser email E telefone)📧📞.
                4 - Para adicionar seu telefone é necessário começar com o seu DD e depois o numero do celular, \nno total contendo 11 digitos(Exemplo: 11999990000)""");
    try{
        System.out.println("\nDigite seu nome e sobrenome(ou segundo nome): ");
        String nome = sc.nextLine();

        System.out.println("Digite sua idade:");
        String idade = sc.nextLine();

        System.out.println("Digite seu email: ");
        String email = sc.nextLine();

        System.out.println("Digite seu telefone:");
        String telefone = sc.nextLine();

        var userEntrada = new UsuarioEntrada(nome, idade, email, telefone);

        Usuario usuarioCriado = userService.criarUsuario(userEntrada);

        System.out.println("\nUsuario cridado com sucesso✅!");

        System.out.println(usuarioCriado);
    }catch(IllegalArgumentException e){
        System.out.println("\nErro ao criar usuario❌");
        e.getMessage();
    }

    }
}
