package org.sistema.services;

import org.sistema.model.Cartao;
import org.sistema.model.TipoCartao;
import org.sistema.model.TipoUsuario;
import org.sistema.model.Usuario;

public class CartaoInfantil implements ValidaCartao{
    @Override
    public String validar(Usuario usuario) {
        if (usuario.getTipoUsuario()!= TipoUsuario.CRIANCA){
            return "\nCartão Infantil é apenas para Criança";
        }
        if (usuario.getIdade() < 5 || usuario.getIdade() > 8 ){
            return "\n Cartão Infantil é apenas para Crianças entre 5 e 8 anos";
        }
        for (Cartao cartao : usuario.getListaCartoes()){
            if (cartao.getTipoCartao() == TipoCartao.INFANTIL){
                return "\n Usúario já possui cartão infantil";
            }
        }

        return null;
    }
}
