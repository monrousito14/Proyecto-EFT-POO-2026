package com.monrousito14.luthierapp.controller;

import com.monrousito14.luthierapp.repository.InstrumentoRepository;
import com.monrousito14.luthierapp.model.Instrumento;
import java.util.List;

public class InstrumentoController {
    
    private InstrumentoRepository repository;

    public InstrumentoController(InstrumentoRepository repository){
        this.repository = repository;
    }

    public boolean registrarInstrumento(Instrumento instrumento){

        if (instrumento == null) {
            throw new IllegalArgumentException("El instrumento no puede ser nulo");
        }

        return repository.guardar(instrumento);
    }

    public List<Instrumento> listarInstrumentos(){
        
        return repository.obtenerTodos();
    }

    public Instrumento buscarInstrumento(String codigo){

        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El codigo no puede estar vacio!");
        }

        return repository.buscarPorCodigo(codigo);
    }

    public boolean actualizarInstrumento(Instrumento instrumento){
        
        if (instrumento == null) {
            throw new IllegalArgumentException("El instrumento no puede ser nulo");
        }

        return repository.actualizar(instrumento);
    }

    public boolean eliminarInstrumento(String codigo){

        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El codigo no puede estar vacio!");
        }

        return repository.eliminar(codigo);
    }
}
