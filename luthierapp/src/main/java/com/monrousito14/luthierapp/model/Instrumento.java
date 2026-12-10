package com.monrousito14.luthierapp.model;

public abstract class Instrumento implements GeneradorOrdenServicio {

    private String codigo;
    private String marca;
    private String modelo;
    private int anioFabricacion;
    private double costoBase;
    private Estado estado;
    private Musico musico;

    public void setMarca(String marca) {

        if (marca == null || marca.isBlank() || marca.length() < 2 || marca.length() > 20) {

            throw new IllegalArgumentException("La marca del instrumento debe tener entre 2 y 20 caracteres");

        } else {

            this.marca = marca;

        }
    }

    public void setModelo(String modelo) {
        if (modelo == null || modelo.isBlank() || modelo.length() < 2 || modelo.length() > 15) {

            throw new IllegalArgumentException("El modelo del instrumento debe tener entre 2 y 15 caracteres");

        } else {

            this.modelo = modelo;

        }
    }

    public void setAnioFabricacion(int anioFabricacion) {

        if (anioFabricacion < 1900 || anioFabricacion > 2026) {

            throw new IllegalArgumentException("El año de fabricacion del instrumento debe estar entre 1900 y 2026");

        } else {

            this.anioFabricacion = anioFabricacion;

        }
    }

    public void setCostoBase(double costoBase) {

        if (!Double.isFinite(costoBase) || costoBase < 5000 || costoBase > 100000) {

            throw new IllegalArgumentException("El costo base del instrumento debe estar entre 5000 y 100000");

        } else {

            this.costoBase = costoBase;

        }
    }

    public void setEstado(Estado estado) {

        if (estado == null) {

            throw new IllegalArgumentException("El estado del instrumento no puede ser nulo");

        } else {

            this.estado = estado;
        }
    }

    public void setMusico(Musico musico) {

        if (musico == null) {

            throw new IllegalArgumentException("El musico asociado al instrumento no puede ser nulo");

        } else {

            this.musico = musico;

        }
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAnioFabricacion() {
        return anioFabricacion;
    }

    public double getCostoBase() {
        return costoBase;
    }

    public Estado getEstado() {
        return estado;
    }

    public Musico getMusico() {
        return musico;
    }

    public String getCodigo() {
        return codigo;
    }

    public Instrumento(String codigo, String marca, String modelo, int anioFabricacion, double costoBase, Estado estado,
            Musico musico) {

        if (codigo == null || !codigo.matches("INS-[0-9]{3}")) {

            throw new IllegalArgumentException("El codigo del instrumento debe tener el formato INS-XXX");

        } else {

            this.codigo = codigo;

        }

        if (marca == null || marca.isBlank() || marca.length() < 2 || marca.length() > 20) {

            throw new IllegalArgumentException("La marca del instrumento debe tener entre 2 y 20 caracteres");

        } else {

            this.marca = marca;

        }

        if (modelo == null || modelo.isBlank() || modelo.length() < 2 || modelo.length() > 15) {

            throw new IllegalArgumentException("El modelo del instrumento debe tener entre 2 y 15 caracteres");

        } else {

            this.modelo = modelo;
        }

        if (anioFabricacion < 1900 || anioFabricacion > 2026) {

            throw new IllegalArgumentException("El año de fabricacion del instrumento debe estar entre 1900 y 2026");

        } else {

            this.anioFabricacion = anioFabricacion;

        }

        if ( !Double.isFinite(costoBase) || costoBase < 5000 || costoBase > 100000) {

            throw new IllegalArgumentException("El costo base del instrumento debe estar entre 5000 y 100000");

        } else {

            this.costoBase = costoBase;

        }

        if (estado == null) {

            throw new IllegalArgumentException("El estado del instrumento no puede ser nulo");

        } else {

            this.estado = estado;
        }

        if (musico == null) {

            throw new IllegalArgumentException("El musico asociado al instrumento no puede ser nulo");

        } else {

            this.musico = musico;

        }

    }

    public abstract double calcularCostoCalibracion();

    @Override

    public String generarResumenOrden() {

        return "Codigo: " + getCodigo()
                + "\n Marca: " + getMarca()
                + "\n Modelo: " + getModelo()
                + "\n Año de Fabricacion: " + getAnioFabricacion()
                + "\n Musico Asociado: " + getMusico().getNombre() + " " + getMusico().getApellido()
                + "\n Estado: " + getEstado()
                + "\n Costo de Calibracion: $" + calcularCostoCalibracion();
    }


    public abstract String getTipo();

}
