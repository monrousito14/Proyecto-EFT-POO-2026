package com.monrousito14.luthierapp.repository;

import com.monrousito14.luthierapp.dao.InstrumentoDAO;
import com.monrousito14.luthierapp.model.Instrumento;
import java.util.List;

public class InstrumentoRepository {


    private InstrumentoDAO instrumentoDAO;

    public InstrumentoRepository(InstrumentoDAO instrumentoDAO) {
        this.instrumentoDAO = instrumentoDAO;
    }

    public boolean guardar (Instrumento instrumento) {

        return instrumentoDAO.registrar(instrumento);
    }

    public List<Instrumento> obtenerTodos() {
        return instrumentoDAO.listarTodos();
    }

    public Instrumento buscarPorCodigo (String codigo) {

        return instrumentoDAO.buscarPorCodigo(codigo);
    }
    
    public boolean actualizar (Instrumento instrumento) {

        return instrumentoDAO.actualizar(instrumento);
    }

    public boolean eliminar (String codigo) {

        return instrumentoDAO.eliminar(codigo);

    }
}
