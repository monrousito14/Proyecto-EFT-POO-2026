package com.monrousito14.luthierapp.model;

public enum Estado {

    RECIBIDO, EN_CALIBRACION, LISTO, ENTREGADO;


    public Estado siguiente(){

        switch (this) {
            case RECIBIDO:
                return EN_CALIBRACION;

            case EN_CALIBRACION:
                return LISTO;
            
            case LISTO:
                return ENTREGADO;

            default:
                return this;
        }

    }

    public boolean esFinal(){
        return this == ENTREGADO;
    }

}


