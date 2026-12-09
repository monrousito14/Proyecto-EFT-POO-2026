package com.monrousito14.luthierapp.dao;

import java.util.List;

import com.monrousito14.luthierapp.model.Instrumento;

public interface InstrumentoDAO {

    boolean registrar (Instrumento instrumento);

    List<Instrumento> listarTodos ();

    Instrumento buscarPorCodigo (String codigo);

    boolean actualizar (Instrumento instrumento);

    boolean eliminar (String codigo);


    
}