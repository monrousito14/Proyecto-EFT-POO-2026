package com.monrousito14.luthierapp.model;

public class Guitarra extends Instrumento{
    
    private int cuerdas;
    private String tipoGuitarra;

    public int getCuerdas() {
        return cuerdas;
    }

    public void setCuerdas(int cuerdas) {
        
        if (cuerdas != 6 && cuerdas != 7 && cuerdas != 12) {

            throw new IllegalArgumentException ("El numero de cuerdas debe ser 6, 7 o 12");

        } else {

            this.cuerdas = cuerdas;
        }
    }

    public String getTipoGuitarra() {
        return tipoGuitarra;
    }

    public void setTipoGuitarra(String tipoGuitarra) {
        
        if (tipoGuitarra == null || tipoGuitarra.isBlank() || ( !tipoGuitarra.equalsIgnoreCase("Acústica") && !tipoGuitarra.equalsIgnoreCase("Eléctrica") && !tipoGuitarra.equalsIgnoreCase("Clásica"))) {

            throw new IllegalArgumentException ("El tipo de guitarra debe ser Acústica, Eléctrica o Clásica");
        } else {

            this.tipoGuitarra = tipoGuitarra;
        }
    }

    public Guitarra(String codigo, String marca, String modelo, int anioFabricacion, double costoBase, Estado estado,
            Musico musico, int cuerdas, String tipoGuitarra) {

        super(codigo, marca, modelo, anioFabricacion, costoBase, estado, musico);

        if (cuerdas != 6 && cuerdas != 7 && cuerdas != 12) {

            throw new IllegalArgumentException ("El numero de cuerdas debe ser 6, 7 o 12");

        } else {

            this.cuerdas = cuerdas;
        }

        if (tipoGuitarra == null || tipoGuitarra.isBlank() || ( !tipoGuitarra.equalsIgnoreCase("Acústica" ) && !tipoGuitarra.equalsIgnoreCase("Eléctrica") && !tipoGuitarra.equalsIgnoreCase("Clásica"))) {

            throw new IllegalArgumentException ("El tipo de guitarra debe ser Acústica, Eléctrica o Clásica");
        } else {

            this.tipoGuitarra = tipoGuitarra;
        }

    }

<<<<<<< HEAD
    @Override
    
    public double calcularCostoCalibracion() {

        double costo = getCostoBase() + (1000 * cuerdas);

        if (tipoGuitarra.equalsIgnoreCase("Eléctrica")) {

           costo += 5000;
        }

        return costo;

    }
=======
    public int getCuerdas() {
        return cuerdas;
    }

    public void setCuerdas(int cuerdas) {
        this.cuerdas = cuerdas;
    }

    public String getTipoGuitarra() {
        return tipoGuitarra;
    }

    public void setTipoGuitarra(String tipoGuitarra) {
        this.tipoGuitarra = tipoGuitarra;
    }

    @Override 
    public  calcularCostoCalibracion();
>>>>>>> c7b5e6e (solucionando problemas en mis commit (commit individual))

}
