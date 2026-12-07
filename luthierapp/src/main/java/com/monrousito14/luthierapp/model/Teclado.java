package com.monrousito14.luthierapp.model;

public class Teclado extends Instrumento{
    
    private int teclas;
    private String tipoAccion;

    public Teclado(String codigo, String marca, String modelo, int anioFabricacion, double costoBase, Estado estado,
            Musico musico, int teclas, String tipoAccion) {
                
        super(codigo, marca, modelo, anioFabricacion, costoBase, estado, musico);
        this.teclas = teclas;
        this.tipoAccion = tipoAccion;
    }


}
