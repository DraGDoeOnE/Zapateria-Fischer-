package com.example.zapateriafischer.dao;

import com.example.zapateriafischer.model.Cliente;

import java.util.List;

public interface ClienteDAO {

    List<Cliente> obtenerTodos() throws PersistenciaException;

    void insertar(Cliente cliente) throws PersistenciaException;

    boolean actualizar(Cliente cliente) throws PersistenciaException;

    boolean eliminar(String rut) throws PersistenciaException;
}
