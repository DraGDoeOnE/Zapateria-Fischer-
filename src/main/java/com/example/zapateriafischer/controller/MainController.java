package com.example.zapateriafischer.controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class MainController {

    @FXML
    private Button btnClientes, btnVentas, btnCerrarSesion;

    //initialize
    public void initialize(){

        //asignar
        btnClientes.setOnAction(event -> abrirCliente());
        btnVentas.setOnAction(event -> abrirventa());
        btnCerrarSesion.setOnAction(event -> cerrarSesion());
    }

    //metodo cliente
    public void abrirCliente(){
        try {

            //cargar clientre
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/example/zapateriafischer/ClienteView.fxml"));

            Parent root = loader.load();

            //crear ventana
            Stage ventana = new Stage();

            ventana.setTitle("Zapateria Fischer - Gestion de Clientes");
            ventana.setScene(new Scene(root));

            // mostrar la ventana
            ventana.show();

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    //metodoventa
    public void abrirventa(){
        try {

            //cargar venta
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/example/zapateriafischer/VentaView.fxml"));

            Parent root = loader.load();

            //crear ventana
            Stage ventana = new Stage();

            ventana.setTitle("Zapateria Fischer - Venta de Calzado");
            ventana.setScene(new Scene(root));

            // mostrar la ventana
            ventana.show();

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // metodo cerrar
    public void cerrarSesion(){
        Platform.exit();
    }






}
