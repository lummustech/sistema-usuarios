package org.sistema.model;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class Usuario {
    private String nome;
    private Integer idade;
    private String cpf;
    private TipoUsuario tipoUsuario;
    private List<Cartao> listaCartoes;

    public Usuario(String nome, Integer idade, String cpf) {
        this.nome = nome;
        this.idade = idade;
        this.cpf = cpf;
        atualizaTipoUsuario();
        listaCartoes = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
        atualizaTipoUsuario();
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public TipoUsuario getTipoUsuario() {
        return tipoUsuario;
    }

    public List<Cartao> getListaCartoes() {
        return listaCartoes;
    }

    private void atualizaTipoUsuario() {
        if (idade < 12) {
            this.tipoUsuario = TipoUsuario.CRIANCA;
        } else if (idade < 18) {
            this.tipoUsuario = TipoUsuario.ADOLESCENTE;
        } else if (idade < 60) {
            this.tipoUsuario = TipoUsuario.ADULTO;
        } else {
            this.tipoUsuario = TipoUsuario.IDOSO;
        }
    }

    public void adicionarCartao(Cartao cartao){
        listaCartoes.add(cartao);
    }
}

