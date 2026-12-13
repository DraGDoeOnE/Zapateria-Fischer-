package com.example.zapateriafischer.dao;

import com.example.zapateriafischer.conexion.ConexionBD;
import com.example.zapateriafischer.model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAOImpl implements ClienteDAO{
    @Override
    public List<Cliente> obtenerTodos() throws PersistenciaException {
        List<Cliente> cliente = new ArrayList<>();

        // crear lka query
        String query = "SELECT * FROM cliente";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while(rs.next()){
                Cliente usuario = new Cliente(
                        rs.getString("rut"),
                        rs.getString("nombres"),
                        rs.getString("apellido_paterno"),
                        rs.getString("apellido_materno"),
                        rs.getString("telefono"),
                        rs.getString("correo")
                );
                cliente.add(usuario);
            }

        } catch (SQLException e) {
            throw new PersistenciaException("Error en obtener el cliente.", e);
        }

        return cliente;

    }

    @Override
    public void insertar(Cliente cliente) throws PersistenciaException {
        String query = "INSERT INTO cliente " +
                "(rut, nombres, Apellido_Paterno, Apellido_Materno, Telefono, Correo) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(query)) {

            ps.setString(1, cliente.getRut());
            ps.setString(2, cliente.getNombres());
            ps.setString(3, cliente.getApellidoPaterno());
            ps.setString(4, cliente.getApellidoMaterno());
            ps.setString(5, cliente.getTelefono());
            ps.setString(6, cliente.getCorreo());

            ps.executeUpdate();
            System.out.println("cliente fue guardado exitosamente!");

        }catch (SQLException e){
            throw new PersistenciaException("Error al insertar un cliente.", e);
        }
    }

    @Override
    public boolean actualizar(Cliente cliente) throws PersistenciaException {

        String query = "UPDATE cliente SET Nombres=?, Apellido_Paterno=?, Apellido_Materno=?, Telefono=?, Correo=? WHERE Rut=?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(query)) {


            ps.setString(1, cliente.getNombres());
            ps.setString(2, cliente.getApellidoPaterno());
            ps.setString(3, cliente.getApellidoMaterno());
            ps.setString(4, cliente.getTelefono());
            ps.setString(5, cliente.getCorreo());
            ps.setString(6, cliente.getRut());


            int filas = ps.executeUpdate();

            return filas>0;

        }catch (SQLException e){
            throw new PersistenciaException("Error al modificar un cliente.", e);
        }
    }

    @Override
    public boolean eliminar(String rut) throws PersistenciaException {
        String query = "DELETE FROM cliente WHERE rut = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(query)) {

            ps.setString(1, rut);

            int filas = ps.executeUpdate();

            return filas>0;

        }catch (SQLException e){
            throw new PersistenciaException("Error al eliminar un cliente.", e);
        }
    }

}
