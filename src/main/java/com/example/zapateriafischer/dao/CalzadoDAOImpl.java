package com.example.zapateriafischer.dao;

import com.example.zapateriafischer.conexion.ConexionBD;
import com.example.zapateriafischer.model.*;

import java.sql.*;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CalzadoDAOImpl implements CalzadoDAO {

    private static final int TIPO_ZAPATILLA = 1;
    private static final int TIPO_ZAPATO_FORMAL = 2;
    private static final int TIPO_BOTA = 3;

    @Override
    public List<Calzado> listarTodos() throws PersistenciaException {

        List<Calzado> calzados = new ArrayList<>();
        String query = "SELECT c.codigo, c.id_tipo, c.estado, c.marca, c.talla, c.color, c.material, " +
                "cl.rut, cl.nombres, cl.apellido_paterno, cl.apellido_materno, cl.telefono, cl.correo, " +
                "z.tipo_uso, z.amortiguacion, " +
                "zf.tipo_cierre, zf.altura_taco, " +
                "b.altura_cana, b.impermeable " +
                "FROM calzado c " +
                "INNER JOIN cliente cl ON c.rut_cliente = cl.rut " +
                "LEFT JOIN zapatilla z ON c.codigo = z.codigo " +
                "LEFT JOIN zapato_formal zf ON c.codigo = zf.codigo " +
                "LEFT JOIN bota b ON c.codigo = b.codigo " +
                "ORDER BY c.codigo";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Cliente cliente = new Cliente(
                        rs.getString("rut"),
                        rs.getString("nombres"),
                        rs.getString("apellido_paterno"),
                        rs.getString("apellido_materno"),
                        rs.getString("telefono"),
                        rs.getString("correo")
                );

                Calzado calzado;
                int idTipo = rs.getInt("id_tipo");

                if (idTipo == TIPO_ZAPATILLA) {
                    calzado = new Zapatilla(
                            rs.getString("codigo"), rs.getString("estado"), rs.getString("marca"),
                            rs.getString("material"), rs.getString("color"), rs.getInt("talla"),
                            cliente, rs.getString("tipo_uso"), rs.getString("amortiguacion")
                    );
                } else if (idTipo == TIPO_ZAPATO_FORMAL) {
                    calzado = new ZapatoFormal(
                            rs.getString("codigo"), rs.getString("estado"), rs.getString("marca"),
                            rs.getString("material"), rs.getString("color"), rs.getInt("talla"),
                            cliente, rs.getString("tipo_cierre"), rs.getInt("altura_taco")
                    );
                } else {
                    calzado = new Bota(
                            rs.getString("codigo"), rs.getString("estado"), rs.getString("marca"),
                            rs.getString("material"), rs.getString("color"), rs.getInt("talla"),
                            cliente, rs.getString("altura_cana"), rs.getBoolean("impermeable")
                    );
                }

                calzados.add(calzado);
            }
        } catch (SQLException e) {
            throw new PersistenciaException(
                    "No fue posible listar los calzados desde la base de datos.", e
            );
        }
        return calzados;
    }

    @Override
    public void guardar(Calzado calzado) throws PersistenciaException {

        String query = "INSERT INTO calzado (codigo, id_tipo, estado, marca, talla, color, material, rut_cliente) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.obtenerConexion()) {
            try (PreparedStatement ps = conexion.prepareStatement(query)) {
                ps.setString(1, calzado.getCodigo());
                ps.setInt(2, obtenerIdTipo(calzado));
                ps.setString(3, calzado.getEstado());
                ps.setString(4, calzado.getMarca());
                ps.setInt(5, calzado.getTalla());
                ps.setString(6, calzado.getColor());
                ps.setString(7, calzado.getMaterial());
                ps.setString(8, calzado.getCliente().getRut());
                ps.executeUpdate();
            }

            if (calzado instanceof Zapatilla zapatilla) {
                String queryhija = "INSERT INTO zapatilla (codigo, tipo_uso, amortiguacion) VALUES (?, ?, ?)";
                try (PreparedStatement ps = conexion.prepareStatement(queryhija)) {
                    ps.setString(1, zapatilla.getCodigo());
                    ps.setString(2, zapatilla.getTipoUso());
                    ps.setString(3, zapatilla.getAmortiguacion());
                    ps.executeUpdate();
                }
            } else if (calzado instanceof ZapatoFormal formal) {
                String queryhija = "INSERT INTO zapato_formal (codigo, tipo_cierre, altura_taco) VALUES (?, ?, ?)";
                try (PreparedStatement ps = conexion.prepareStatement(queryhija)) {
                    ps.setString(1, formal.getCodigo());
                    ps.setString(2, formal.getTipoCierre());
                    ps.setInt(3, formal.getAlturaTaco());
                    ps.executeUpdate();
                }
            } else if (calzado instanceof Bota bota) {
                String queryhija = "INSERT INTO bota (codigo, altura_cana, impermeable) VALUES (?, ?, ?)";
                try (PreparedStatement ps = conexion.prepareStatement(queryhija)) {
                    ps.setString(1, bota.getCodigo());
                    ps.setString(2, bota.getAlturaCana());
                    ps.setBoolean(3, bota.isImpermeable());
                    ps.executeUpdate();
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException(
                    "No fue posible registrar el calzado en la base de datos.", e
            );
        }
    }

    @Override
    public void actualizar(Calzado calzado) throws PersistenciaException {

        String query = "UPDATE calzado SET estado = ?, marca = ?, talla = ?, color = ?, material = ?, rut_cliente = ? " +
                "WHERE codigo = ?";

        try (Connection conexion = ConexionBD.obtenerConexion()) {
            try (PreparedStatement ps = conexion.prepareStatement(query)) {
                ps.setString(1, calzado.getEstado());
                ps.setString(2, calzado.getMarca());
                ps.setInt(3, calzado.getTalla());
                ps.setString(4, calzado.getColor());
                ps.setString(5, calzado.getMaterial());
                ps.setString(6, calzado.getCliente().getRut());
                ps.setString(7, calzado.getCodigo());
                ps.executeUpdate();
            }

            if (calzado instanceof Zapatilla zapatilla) {
                String queryhija = "UPDATE zapatilla SET tipo_uso = ?, amortiguacion = ? WHERE codigo = ?";
                try (PreparedStatement ps = conexion.prepareStatement(queryhija)) {
                    ps.setString(1, zapatilla.getTipoUso());
                    ps.setString(2, zapatilla.getAmortiguacion());
                    ps.setString(3, zapatilla.getCodigo());
                    ps.executeUpdate();
                }
            } else if (calzado instanceof ZapatoFormal formal) {
                String queryhija = "UPDATE zapato_formal SET tipo_cierre = ?, altura_taco = ? WHERE codigo = ?";
                try (PreparedStatement ps = conexion.prepareStatement(queryhija)) {
                    ps.setString(1, formal.getTipoCierre());
                    ps.setInt(2, formal.getAlturaTaco());
                    ps.setString(3, formal.getCodigo());
                    ps.executeUpdate();
                }
            } else if (calzado instanceof Bota bota) {
                String queryhija = "UPDATE bota SET altura_cana = ?, impermeable = ? WHERE codigo = ?";
                try (PreparedStatement ps = conexion.prepareStatement(queryhija)) {
                    ps.setString(1, bota.getAlturaCana());
                    ps.setBoolean(2, bota.isImpermeable());
                    ps.setString(3, bota.getCodigo());
                    ps.executeUpdate();
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException(
                    "No fue posible actualizar el calzado en la base de datos.", e
            );
        }
    }

    @Override
    public void eliminar(String codigo) throws PersistenciaException {

        String query = "DELETE FROM calzado WHERE codigo = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(query)) {
            ps.setString(1, codigo);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException(
                    "No fue posible eliminar el calzado en la base de datos.", e
            );
        }
    }

    private int obtenerIdTipo(Calzado calzado) {
        if (calzado instanceof Zapatilla) {
            return TIPO_ZAPATILLA;
        }
        if (calzado instanceof ZapatoFormal) {
            return TIPO_ZAPATO_FORMAL;
        }
        return TIPO_BOTA;
    }
}
