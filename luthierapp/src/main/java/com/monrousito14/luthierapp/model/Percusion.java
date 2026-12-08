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

    public int getPiezas() {
        return piezas;
    }

    public void setPiezas(int piezas) {

        if (piezas <= 0) {
            throw new IllegalArgumentException("Cantidad de piezas debe ser mayor a 0!");
        }
        else {
            this.piezas = piezas;
        }
    }

    public String getTipoParche() {
        return tipoParche;
    }

    public void setTipoParche(String tipoParche) {
        
        if (tipoParche == null || tipoParche.isBlank()) {
            throw new IllegalArgumentException("El tipo de parche no puede estar vacio");
        }
        else {
            this.tipoParche = tipoParche;
        }
    }

    @Override 
    public abstract double calcularCostoCalibracion();
   
}
