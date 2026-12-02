package org.sistema.model;

import java.awt.*;

public class Cartao {

    //Criar a classe Cartao no package model com os atributos privados: id (Long),
    // nomeCartao (String), numeroCartao (String), usuario (Usuario) e tipoCartao
    // (TipoCartao), com construtor e getters/setters.

    private Long id;
    private String nomeCartao;
    private String numeroCartao;
    private Usuario usuario;
    private TipoCartao tipoCartao;

    public Cartao(Long id, String nomeCartao, String numeroCartao, Usuario usuario, TipoCartao tipoCartao) {
        this.id = id;
        this.nomeCartao = nomeCartao;
        this.numeroCartao = numeroCartao;
        this.usuario = usuario;
        this.tipoCartao = tipoCartao;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNomeCartao() {
        return nomeCartao;
    }

    public void setNomeCartao(String nomeCartao) {
        this.nomeCartao = nomeCartao;
    }

    public String getNumeroCartao() {
        return numeroCartao;
    }

    public void setNumeroCartao(String numeroCartao) {
        this.numeroCartao = numeroCartao;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public TipoCartao getTipoCartao() {
        return tipoCartao;
    }

    public void setTipoCartao(TipoCartao tipoCartao) {
        this.tipoCartao = tipoCartao;
    }

    @Override
    public String toString() {
        return  "\n---------------------------------" +
                "\nCartao: " + nomeCartao +
                "\nID: " + id +
                "\nNumero do cartao: " + numeroCartao +
                "\nUsuario: " + usuario.getNome() +
                "\n---------------------------------";
    }
}
