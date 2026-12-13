package com.example.zapateriafischer.controller;

import com.example.zapateriafischer.dao.ClienteDAO;
import com.example.zapateriafischer.dao.ClienteDAOImpl;
import com.example.zapateriafischer.dao.PersistenciaException;
import com.example.zapateriafischer.model.Cliente;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ClienteController {

    @FXML
    private TextField txtBuscarRut;

    @FXML
    private TextField txtBuscarNombre;

    @FXML
    private Button btnBuscar;

    @FXML
    private Button btnLimpiarFiltros;

    @FXML
    private Button btnCrear;

    @FXML
    private Button btnEditar;

    @FXML
    private Button btnEliminar;

    @FXML
    private Button btnLimpiarFormulario;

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

    private final ClienteDAO clienteDAO = new ClienteDAOImpl();
    private final ObservableList<Cliente> listaClientes = FXCollections.observableArrayList();

    public void initialize(){

        //acciones de los botones
        btnCrear.setOnAction(e -> agregarCliente());
        btnEditar.setOnAction(e -> editarCliente());
        btnEliminar.setOnAction(e -> eliminarCliente());
        btnBuscar.setOnAction(e -> buscarCliente());
        btnLimpiarFiltros.setOnAction(e -> limpiarFiltros());
        btnLimpiarFormulario.setOnAction(e -> limpiarFormulario());

        // Configurar columnas
        colRut.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getRut()));
        colNombres.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getNombres()));
        colApellidoPaterno.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getApellidoPaterno()));
        colApellidoMaterno.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getApellidoMaterno()));
        colTelefono.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getTelefono()));
        colCorreo.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getCorreo()));

        tblClientes.setItems(listaClientes);
        cargarCliente();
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
    private void cargarCliente(){
        try {
            listaClientes.setAll(clienteDAO.obtenerTodos());
        }catch (PersistenciaException e) {
            lblMensaje.setText("Error: " + e.getMessage());
        }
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

            clienteDAO.insertar(nuevo);
            cargarCliente();
            limpiarFormulario(); //metodo para despues
            lblMensaje.setText("Cliente registrado correctamente.");

        } catch (IllegalArgumentException | PersistenciaException e) {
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

            clienteDAO.actualizar(seleccionado);
            tblClientes.refresh();
            limpiarFormulario(); //metodo para despues
            lblMensaje.setText("Cliente actualizado correctamente.");

        } catch (IllegalArgumentException | PersistenciaException e) {
            lblMensaje.setText("Error: " + e.getMessage());
        }
    }

    private void eliminarCliente() {

        Cliente seleccionado = tblClientes.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            lblMensaje.setText("Seleccione un cliente de la tabla para eliminar.");
            return;
        }

        try {
            clienteDAO.eliminar(seleccionado.getRut());
            cargarCliente();
            limpiarFormulario();
            lblMensaje.setText("Pedido " + seleccionado.getRut() + " eliminado.");

        }catch (PersistenciaException e) {
            lblMensaje.setText("Error: " + e.getMessage());
        }
        listaClientes.remove(seleccionado);
        limpiarFormulario();
        lblMensaje.setText("Cliente eliminado.");
    }

    //metodo BuscarCliente
    private void buscarCliente() {

        String rut = txtBuscarRut.getText().trim().toLowerCase();
        String nombre = txtBuscarNombre.getText().trim().toLowerCase();

        ObservableList<Cliente> filtrados = FXCollections.observableArrayList();

        for (Cliente c : listaClientes) {
            boolean coincideRut = rut.isEmpty() || c.getRut().toLowerCase().contains(rut);
            String nombreCompleto = (c.getNombres() + " " + c.getApellidoPaterno() + " " + c.getApellidoMaterno()).toLowerCase();
            boolean coincideNombre = nombre.isEmpty() || nombreCompleto.contains(nombre);

            if (coincideRut && coincideNombre) {
                filtrados.add(c);
            }
        }
        tblClientes.setItems(filtrados);
        lblMensaje.setText("Resultados encontrados: " + filtrados.size());
    }

    //metodo limpiar
    private void limpiarFiltros() {
        txtBuscarRut.clear();
        txtBuscarNombre.clear();
        tblClientes.setItems(listaClientes);
        lblMensaje.setText("Filtros limpiados.");
    }

    //limpiarFormulario
    private void limpiarFormulario() {
        txtRut.clear();
        txtRut.setDisable(false);
        txtNombres.clear();
        txtApellidoPaterno.clear();
        txtApellidoMaterno.clear();
        txtTelefono.clear();
        txtCorreo.clear();
        tblClientes.getSelectionModel().clearSelection();
    }









}
