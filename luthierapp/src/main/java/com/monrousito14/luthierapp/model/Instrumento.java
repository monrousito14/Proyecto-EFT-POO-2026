package com.monrousito14.luthierapp.model;

public abstract class Instrumento {
    
private String codigo;
private String marca;
private String modelo;
private int anioFabricacion;
private double costoBase;
private Estado estado;
private Musico musico;

public Instrumento(String codigo, String marca, String modelo, int anioFabricacion, double costoBase, Estado estado,
        Musico musico) {
    this.codigo = codigo;
    this.marca = marca;
    this.modelo = modelo;
    this.anioFabricacion = anioFabricacion;
    this.costoBase = costoBase;
    this.estado = estado;
    this.musico = musico;
}

}
