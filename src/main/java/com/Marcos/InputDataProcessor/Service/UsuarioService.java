package com.Marcos.InputDataProcessor.Service;

import com.Marcos.InputDataProcessor.DTO.UsuarioEntrada;
import com.Marcos.InputDataProcessor.Domain.Usuario;

import java.util.Arrays;
import java.util.Optional;

public class UsuarioService {

    private Optional<String> cadastroNome(String nome){
        if(nome == null || nome.isBlank()) return Optional.empty();

        var nomePersonalizado = nome.trim();

        var quantidade = Arrays.stream(nomePersonalizado.split("\\s+"))
                .count();

        if (quantidade >= 2){
            return Optional.of(nomePersonalizado);
        }

        return Optional.empty();
    }

    private Optional<Integer> cadastroIdade(String idade){
        if(idade == null || idade.isBlank()) return Optional.empty();

        try{
            var idadePersonalizada = Integer.parseInt(idade);
            if(idadePersonalizada >= 12){
                return Optional.of(idadePersonalizada);
            }
        } catch (NumberFormatException e) {
            return Optional.empty();
        }

        return Optional.empty();
    }

    private Optional<String> cadastroTel(String telefone){
        if(telefone == null || telefone.isBlank()){
            return Optional.empty();
        }

        var indexTel = telefone.length();

        if(indexTel == 11){
            return Optional.of(telefone);
        } return Optional.empty();

    }

    private Optional<String> cadastroEmail(String email){
        if(email == null || email.isBlank()){
            return Optional.empty();
        }

        var indexOf = email.indexOf("@");
        var lastIndexOf = email.lastIndexOf("@");
        var contains = email.contains(".");

        if(indexOf >= 0 && indexOf == lastIndexOf && contains){
            return Optional.of(email);
        }

        return Optional.empty();

    }

    public Usuario criarUsuario(UsuarioEntrada usuario){
        String nomeValido = cadastroNome(usuario.nome()).orElseThrow(() -> new IllegalArgumentException("Nome invalido!"));
        int idadeValida = cadastroIdade(usuario.idade()).orElseThrow(() -> new IllegalArgumentException("Idade invalida!"));
        Optional<String> emailValido = cadastroEmail(usuario.email());
        Optional<String> telefoneValido = cadastroTel(usuario.telefone());


        if(emailValido.isEmpty() && telefoneValido.isEmpty()){
            throw new IllegalArgumentException("Informe um email ou telefone valido..");
        }

        String email = emailValido.orElse(null);
        String telefone = telefoneValido.orElse(null);

        return new Usuario(nomeValido, idadeValida, email, telefone);


    }
}
