package org.example.zapateriaficher.conexionbd;

import com.example.zapateriafischer.conexion.ConexionBD;

import java.sql.Connection;
import java.sql.SQLException;

public class PruebaConexion {

    public static void main(String[] args) {

        try (Connection conexion = ConexionBD.obtenerConexion()){
            System.out.println("Conexion establecida a la base de datos!");
        }catch (PersistenciaException | SQLException e){
            System.out.println("Error de conexion: " + e.getMessage());
        }

    }

}