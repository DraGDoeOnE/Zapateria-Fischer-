package com.example.zapateriafischer.dao;

import com.example.zapateriafischer.model.Calzado;

import java.util.List;

public class CalzadoDAOImpl implements CalzadoDAO {


    @Override
    public List<Calzado> listarTodos() throws PersistenciaException {
        return List.of();
    }

    @Override
    public void guardar(Calzado calzado) throws PersistenciaException {

    }

    @Override
    public void actualizar(Calzado calzado) throws PersistenciaException {

    }

    @Override
    public void eliminar(String codigo) throws PersistenciaException {

    }
}
