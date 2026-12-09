package com.monrousito14.luthierapp.controller;

import com.monrousito14.luthierapp.dao.InstrumentoDAO;
import com.monrousito14.luthierapp.model.Instrumento;
import java.util.List;

public class InstrumentoController {
    
    private InstrumentoDAO dao;

    public InstrumentoController(InstrumentoDAO dao){
        this.dao = dao;
    }

    public boolean registrarInstrumento(Instrumento instrumento){

        if (instrumento == null) {
            throw new IllegalArgumentException("El isntrumento no puede ser nulo");
        }

        return dao.registrar(instrumento);
    }

    public List<Instrumento> listarInstrumentos(){
        
        return dao.listarTodos();
    }

    public Instrumento buscaInstrumento(String codigo){

        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El codigo no puede estar vacio!");
        }

        return dao.buscarPorCodigo(codigo);
    }

    public boolean actualizarInstrumento(Instrumento instrumento){
        
        if (instrumento == null) {
            throw new IllegalArgumentException("El instrumento no puede estar vacio");
        }

        return dao.actualizar(instrumento);
    }

    public boolean eliminarInstrumento(String codigo){

        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El codigo no puede estar vacio!");
        }

        return dao.eliminar(codigo);
    }
}
