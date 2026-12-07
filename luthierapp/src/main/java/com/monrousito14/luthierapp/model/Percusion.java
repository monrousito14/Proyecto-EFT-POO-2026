package com.monrousito14.luthierapp.model;

public class Percusion extends Instrumento {

    private int piezas;
    private String tipoParche;

    public Percusion(String codigo, String marca, String modelo, int anioFabricacion, double costoBase, Estado estado,
            Musico musico, int piezas, String tipoParche) {
                
        super(codigo, marca, modelo, anioFabricacion, costoBase, estado, musico);
        this.piezas = piezas;
        this.tipoParche = tipoParche;
    }

   
}
