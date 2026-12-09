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
        else if (piezas > 12) {
            throw new IllegalArgumentException("Superaste el limite de piezas");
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
        if (tipoParche.equals("Normal")) {
            this.tipoParche = tipoParche;
        }
        else if (tipoParche.equals("Hidraulico")) {
            this.tipoParche = tipoParche;
        }
        else if (tipoParche.equals("Malla")) {
            this.tipoParche = tipoParche;
        }
        else {
            throw new IllegalArgumentException("El tipo de parche es invalido");
        }
    }

    @Override 
    public double calcularCostoCalibracion(){
        double costo = getCostoBase();
        costo = costo + 3000 * piezas;

        if (tipoParche.equals("Hidraulico")) {
            costo = costo + 10000;
        }

        return costo;
    }
   
}
