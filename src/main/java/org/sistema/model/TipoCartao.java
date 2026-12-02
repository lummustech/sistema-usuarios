package org.sistema.model;

public enum TipoCartao {
    ESTUDANTE("Estudante"),
    IDOSO("Idoso"),
    COMUM("Comum"),
    INFANTIL("Infantil");


    private final String tipoCartao;

    TipoCartao(String tipoCartao){
        this.tipoCartao = tipoCartao;

    }

    public String getTipoCartao() {
        return tipoCartao;
    }


    public static TipoCartao buscarTipoCartao(String texto){
        for(TipoCartao tipoc: values()){
            if(tipoc.tipoCartao.equalsIgnoreCase(texto)){
                return tipoc;
            }
        }
        return null;
    }


}
