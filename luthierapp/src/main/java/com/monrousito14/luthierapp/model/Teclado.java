package com.monrousito14.luthierapp.model;

public class Teclado extends Instrumento {

    private int teclas;
    private String tipoAccion;

    public Teclado(String codigo, String marca, String modelo, int anioFabricacion, double costoBase, Estado estado,
            Musico musico, int teclas, String tipoAccion) {

        super(codigo, marca, modelo, anioFabricacion, costoBase, estado, musico);
        setTeclas(teclas);
        setTipoAccion(tipoAccion);
    }

    public int getTeclas() {
        return this.teclas;
    }

    public String getTipoAccion() {
        return this.tipoAccion;
    }

    public void setTeclas(int teclas) {

        if (teclas <= 0) {
            throw new IllegalArgumentException("Las teclas no puedes ser 0 o negativas");

        }

        if (teclas == 25 || teclas == 49 || teclas == 61 || teclas == 76 || teclas == 88) {
            this.teclas = teclas;
        } else {
            throw new IllegalArgumentException("Solo se permite números como 25, 49, 61, 76 y 88");
        }

    }

    public void setTipoAccion(String tipoAccion) {

        if (tipoAccion == null || tipoAccion.trim().isBlank()) {
            throw new IllegalArgumentException("El tipo de accion no puede estar vacio");
        }

        if (tipoAccion.equalsIgnoreCase("Sin peso")) {
            this.tipoAccion = tipoAccion;

        } else if (tipoAccion.equalsIgnoreCase("Semipesada")) {
            this.tipoAccion = tipoAccion;

        } else if (tipoAccion.equalsIgnoreCase("Pesada")) {
            this.tipoAccion = tipoAccion;
        } else {
            throw new IllegalArgumentException("El tipo de accion es invalido");
        }

    }

    @Override
    public double calcularCostoCalibracion() {
        double costo = getCostoBase();
        costo = costo + 200 * teclas;
        if (tipoAccion.equalsIgnoreCase("Pesada")) {

            costo = costo + 10000;
        }
        return costo;
    }

    @Override
    public String getTipo() {
        return "TECLADO";
    }

    

}
