package org.sistema.services;

import org.sistema.model.Cartao;
import org.sistema.model.TipoCartao;
import org.sistema.model.TipoUsuario;
import org.sistema.model.Usuario;


public class CartaoEstudante implements ValidaCartao {
    
    @Override 
    public String validar(Usuario usuario) {
        for (Cartao c : usuario.getListaCartoes()) {
            if (c.getTipoCartao() == TipoCartao.ESTUDANTE) {
                return "\nUsuário já possui cartão de estudante.";      
         }
        }
        if(usuario.getIdade() < 15){
            return "\nUsuário não possui idade suficiente para ter cartão de estudante.";
        }
        if(usuario.getTipoUsuario() != TipoUsuario.ADOLESCENTE ){
            return "\nCartão de estudante é apenas para adolescentes.";
        }
        return null;
    }
}
    
    
