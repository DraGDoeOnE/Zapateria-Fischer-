package com.example.zapateriafischer.dao;

import com.example.zapateriafischer.model.Calzado;
import java.util.List;

public interface CalzadoDAO {

    List<Calzado> listarTodos() throws PersistenciaException;

    void guardar(Calzado calzado) throws PersistenciaException;
    void actualizar(Calzado calzado) throws PersistenciaException;
    void eliminar(String codigo) throws PersistenciaException;


}
