package com.example.zapateriafischer.controller;

import com.example.zapateriafischer.model.Cliente;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class ClienteController {

    @FXML
    private TextField txtBuscarRut;

    @FXML
    private TextField txtBuscarNombre;

    @FXML
    private TableView<Cliente> tblClientes;

    @FXML
    private TableColumn<Cliente, String> colRut;

    @FXML
    private TableColumn<Cliente, String> colNombres;

    @FXML
    private TableColumn<Cliente, String> colApellidoPaterno;

    @FXML
    private TableColumn<Cliente, String> colApellidoMaterno;

    @FXML
    private TableColumn<Cliente, String> colTelefono;

    @FXML
    private TableColumn<Cliente, String> colCorreo;

    @FXML
    private TextField txtRut;

    @FXML
    private TextField txtNombres;

    @FXML
    private TextField txtApellidoPaterno;

    @FXML
    private TextField txtApellidoMaterno;

    @FXML
    private TextField txtTelefono;

    @FXML
    private TextField txtCorreo;

    @FXML private Label lblMensaje;

    private final ObservableList<Cliente> listaClientes = FXCollections.observableArrayList();

    public void initialize(){

        // Configurar columnas
        colRut.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getRut()));
        colNombres.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNombres()));
        colApellidoPaterno.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getApellidoPaterno()));
        colApellidoMaterno.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getApellidoMaterno()));
        colTelefono.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTelefono()));
        colCorreo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCorreo()));

        tblClientes.setItems(listaClientes);

        tblClientes.getSelectionModel().selectedItemProperty().addListener((obs, anterior, seleccionado) -> {
            if (seleccionado != null) {
                txtRut.setText(seleccionado.getRut());
                txtRut.setDisable(true); // El RUT es llave primaria, no se edita
                txtNombres.setText(seleccionado.getNombres());
                txtApellidoPaterno.setText(seleccionado.getApellidoPaterno());
                txtApellidoMaterno.setText(seleccionado.getApellidoMaterno());
                txtTelefono.setText(seleccionado.getTelefono());
                txtCorreo.setText(seleccionado.getCorreo());
            }
        });
    }

    //metodo crear cliente
    private void agregarCliente() {
        try {
            Cliente nuevo = new Cliente(
                    txtRut.getText(),
                    txtNombres.getText(),
                    txtApellidoPaterno.getText(),
                    txtApellidoMaterno.getText(),
                    txtTelefono.getText(),
                    txtCorreo.getText()
            );

            // Verificar que el RUT no esté repetido
            for (Cliente c : listaClientes) {
                if (c.getRut().equalsIgnoreCase(nuevo.getRut())) {
                    lblMensaje.setText("Error: Ya existe un cliente con el RUT " + nuevo.getRut());
                    return;
                }
            }

            listaClientes.add(nuevo);
            limpiarFormulario(); //metodo para despues
            lblMensaje.setText("Cliente registrado correctamente.");

        } catch (IllegalArgumentException e) {
            lblMensaje.setText("Error: " + e.getMessage());
        }
    }

    //metodo editarCliente
    private void editarCliente() {
        Cliente seleccionado = tblClientes.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            lblMensaje.setText("Seleccione un cliente de la tabla para editar.");
            return;
        }

        try {
            seleccionado.setNombres(txtNombres.getText());
            seleccionado.setApellidoPaterno(txtApellidoPaterno.getText());
            seleccionado.setApellidoMaterno(txtApellidoMaterno.getText());
            seleccionado.setTelefono(txtTelefono.getText());
            seleccionado.setCorreo(txtCorreo.getText());

            tblClientes.refresh();
            limpiarFormulario(); //metodo para despues
            lblMensaje.setText("Cliente actualizado correctamente.");

        } catch (IllegalArgumentException e) {
            lblMensaje.setText("Error: " + e.getMessage());
        }
    }









}
