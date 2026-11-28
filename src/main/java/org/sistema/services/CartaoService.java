package org.sistema.services;

import org.sistema.model.Cartao;
import org.sistema.model.TipoCartao;
import org.sistema.model.TipoUsuario;
import org.sistema.model.Usuario;

import java.util.concurrent.ThreadLocalRandom;

import static org.sistema.model.TipoUsuario.*;

public class CartaoService {

    //Criar CartaoService (package services) com o método criarCartao(Usuario, Cartao),
    // que gera o id do cartão (um contador em memória), vincula o cartão ao usuário e
    // devolve uma mensagem de sucesso (mesmo padrão de retorno em String do UsuarioService).

    public void criarCartao(Usuario usuario, TipoCartao tipoCartao) {
        Integer id = ThreadLocalRandom.current().nextInt(1, 10000);
        Integer numeroCartao = ThreadLocalRandom.current().nextInt(1, 1000000000);
        String numeroCartaoTexto = String.valueOf(numeroCartao);

        if (usuario.getTipoUsuario() == TipoUsuario.CRIANCA && tipoCartao == TipoCartao.INFANTIL) {

            Cartao cartao = new Cartao(id, "INFANTIL", numeroCartaoTexto, usuario, TipoCartao.INFANTIL);
            usuario.adicionarCartao(cartao);
            System.out.println("\nCartão INFANTIL criado com sucesso!");

        } else if (usuario.getTipoUsuario() == TipoUsuario.ADOLESCENTE ||
                usuario.getTipoUsuario() == TipoUsuario.ADULTO && tipoCartao == TipoCartao.ESTUDANTE) {

            Cartao cartao = new Cartao(id, "ESTUDANTE", numeroCartaoTexto, usuario, TipoCartao.ESTUDANTE);
            usuario.adicionarCartao(cartao);
            System.out.println("\nCartão ESTUDANTE criado com sucesso!");

        } else if (usuario.getTipoUsuario() == TipoUsuario.IDOSO && tipoCartao == TipoCartao.IDOSO) {

            Cartao cartao = new Cartao(id, "IDOSO", numeroCartaoTexto, usuario, TipoCartao.IDOSO);
            usuario.adicionarCartao(cartao);
            System.out.println("\nCartão IDOSO criado com sucesso!");

        } else if (tipoCartao == TipoCartao.COMUM) {

            Cartao cartao = new Cartao(id, "COMUM", numeroCartaoTexto, usuario, TipoCartao.COMUM);
            usuario.adicionarCartao(cartao);
            System.out.println("\nCartão COMUM criado com sucesso!");

        } else {
            System.out.println("\nNão é possivel solicitar este tipo de cartão");
        }

    }

    public void listarCartoesUsuario(Usuario usuario) {
        System.out.println();
        System.out.println("\nLista de Cartões:");
        for (Cartao c: usuario.getListaCartoes()) {
            System.out.println(c);
        }
        System.out.println();
    }


}
