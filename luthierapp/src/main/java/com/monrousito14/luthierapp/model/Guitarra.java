package com.monrousito14.luthierapp.model;

public class Guitarra extends Instrumento{
    
    private int cuerdas;
    private String tipoGuitarra;

    public Guitarra(String codigo, String marca, String modelo, int anioFabricacion, double costoBase, Estado estado,
            Musico musico, int cuerdas, String tipoGuitarra) {

        super(codigo, marca, modelo, anioFabricacion, costoBase, estado, musico);
        this.cuerdas = cuerdas;
        this.tipoGuitarra = tipoGuitarra;
    }


}
