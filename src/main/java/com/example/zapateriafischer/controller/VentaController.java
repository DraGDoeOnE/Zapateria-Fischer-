package com.example.zapateriafischer.controller;

import com.example.zapateriafischer.dao.*;
import com.example.zapateriafischer.model.*;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

public class VentaController {

    @FXML
    private ComboBox<String> cmbTipo;

    @FXML
    private ComboBox<String> cmbEstado;

    @FXML
    private ComboBox<String> cmbMarca;

    @FXML
    private ComboBox<String> cmbColor;

    @FXML
    private ComboBox<String> cmbMaterial;

    @FXML
    private ComboBox<Cliente> cmbCliente;

    @FXML
    private ComboBox<String> cmbTipoUso;

    @FXML
    private ComboBox<String> cmbAmortiguacion;

    @FXML
    private ComboBox<String> cmbTipoCierre;

    @FXML
    private ComboBox<String> cmbAlturaCana;

    @FXML
    private Spinner<Integer> spnAlturaTaco;

    @FXML
    private Spinner<Integer> spnTalla;

    @FXML
    private GridPane panelDatos;

    @FXML
    private GridPane panelZapatilla;

    @FXML
    private GridPane panelFormal;

    @FXML
    private GridPane panelBota;

    @FXML
    private CheckBox chkImpermeable;

    @FXML
    private TextField txtCodigo;

    @FXML
    private TextField txtBuscarCodigo;

    @FXML
    private TextField txtBuscarCliente;

    @FXML
    private ComboBox<String> cmbFiltroTipo;

    @FXML
    private ComboBox<String> cmbFiltroEstado;

    @FXML
    private ComboBox<String> cmbFiltroMarca;

    @FXML
    private Button btnLimpiarFormulario;

    @FXML
    private Button btnBuscar;

    @FXML
    private Button btnLimpiarFiltros;

    @FXML
    private Button btnCrear;

    @FXML
    private Button btnGuardar;

    @FXML
    private Button btnEditar;

    @FXML
    private Button btnEliminar;

    @FXML
    private TableView<Calzado> tblCalzados;

    @FXML
    private TableColumn<Calzado, String> colCodigo;

    @FXML
    private TableColumn<Calzado, String> colTipo;

    @FXML
    private TableColumn<Calzado, String> colEstado;

    @FXML
    private TableColumn<Calzado, String> colMarca;

    @FXML
    private TableColumn<Calzado, Number> colTalla;

    @FXML
    private TableColumn<Calzado, String> colPrecio;

    @FXML
    private TableColumn<Calzado, String> colCliente;

    @FXML
    private Label lblDetallePrecio;

    @FXML
    private Label lblDetalleGarantia;

    @FXML
    private Label lblMensaje;

    //declaramos para usar la base de datos en controller
    private final CalzadoDAO calzadoDAO = new CalzadoDAOImpl();

    //declaramos para usar la base de datos en controller
    private final ClienteDAO clienteDAO = new ClienteDAOImpl();

    private final ObservableList<Calzado> listaCalzados = FXCollections.observableArrayList();

    public void initialize() {

        btnLimpiarFormulario.setOnAction(e -> limpiarFormulario());

        //deshabilita panael de datos
        panelDatos.setDisable(true);

        //crear evento boton
        btnCrear.setOnAction(event ->{
            limpiarFormulario();
            panelDatos.setDisable(false);
            cmbEstado.setValue("Solicitado");
            cmbEstado.setDisable(true);
                });

        // Llenar opciones del formulario
        cmbCliente.setOnShowing(e -> cargarClientes());
        cmbTipo.setItems(FXCollections.observableArrayList(
                "Zapatilla", "ZapatoFormal", "Bota"));
        cmbEstado.setItems(FXCollections.observableArrayList(
                "Solicitado", "En preparacion", "Listo para retiro", "Entregado"));
        cmbMarca.setItems(FXCollections.observableArrayList(
                "Generica", "Nacional", "Reconocida"));
        cmbColor.setItems(FXCollections.observableArrayList(
                "Negro", "Blanco", "Cafe", "Azul", "Gris", "Rojo"));
        cmbMaterial.setItems(FXCollections.observableArrayList(
                "Cuero", "Sintetico", "Tela"));


        spnTalla.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(
                30, 46, 40));
        spnAlturaTaco.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(
                1, 8, 3));

        cmbTipoUso.setItems(FXCollections.observableArrayList(
                "Urbana", "Running", "Deportiva"));
        cmbAmortiguacion.setItems(FXCollections.observableArrayList(
                "Basica", "Aire", "Gel"));
        cmbTipoCierre.setItems(FXCollections.observableArrayList(
                "Cordones", "Hebilla", "Sin cordones"));
        cmbAlturaCana.setItems(FXCollections.observableArrayList(
                "Baja", "Media", "Alta"));

        // Mostrar solo los campos del tipo elegido
        cmbTipo.valueProperty().addListener((
                obs, ant, tipo) -> mostrarPorTipo(tipo));

        //botones
        btnBuscar.setOnAction(
                e -> buscarCalzado());
        btnLimpiarFiltros.setOnAction(
                e -> limpiarFiltros());
        btnGuardar.setOnAction(
                event -> crearCalzado());
        btnEditar.setOnAction(
                e -> editarCalzado());
        btnEliminar.setOnAction(
                e -> eliminarCalzado());

        //combobox
        cmbFiltroTipo.setItems(FXCollections.observableArrayList(
                "Todos", "Zapatilla", "ZapatoFormal", "Bota"));
        cmbFiltroEstado.setItems(FXCollections.observableArrayList(
                "Todos", "Solicitado", "En preparacion", "Listo para retiro", "Entregado"));
        cmbFiltroMarca.setItems(FXCollections.observableArrayList(
                "Todos", "Generica", "Nacional", "Reconocida"));

        //columnas
        colCodigo.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getCodigo()));
        colTipo.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getTipo()));
        colEstado.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getEstado()));
        colMarca.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getMarca()));
        colTalla.setCellValueFactory(c ->
                new SimpleIntegerProperty(c.getValue().getTalla()));
        colPrecio.setCellValueFactory(c ->
                new SimpleStringProperty("$" + formatearPrecio(c.getValue().calculoTotal())));
        colCliente.setCellValueFactory(c ->
                new SimpleStringProperty(
                c.getValue().getCliente().getNombres() + " " + c.getValue().getCliente().getApellidoPaterno()
        ));


        //usamos para personalizar la tabla view con etilo css
        tblCalzados.setRowFactory(tv -> new TableRow<>() {


            @Override
            protected void updateItem(Calzado calzado, boolean empty) {

                super.updateItem(calzado, empty);
                getStyleClass().removeAll(
                        "fila-solicitado", "fila-preparacion", "fila-listo", "fila-entregado");

                if (!empty && calzado != null) {
                    switch (calzado.getEstado()) {
                        case "Solicitado" -> getStyleClass().add("fila-solicitado");
                        case "En preparacion" -> getStyleClass().add("fila-preparacion");
                        case "Listo para retiro" -> getStyleClass().add("fila-listo");
                        case "Entregado" -> getStyleClass().add("fila-entregado");
                    }
                }
            }
        });

        tblCalzados.setItems(listaCalzados);

        //mostrar detalle
        tblCalzados.getSelectionModel().selectedItemProperty().addListener((observable, anterior, seleccionado) -> mostrarDetalle(seleccionado));

        //cargarcalzados al dao
        cargarCalzados();
    }

    private void cargarClientes() {
        try {
            cmbCliente.getItems().setAll(clienteDAO.obtenerTodos());
        } catch (PersistenciaException e) {
            lblMensaje.setText("Error al cargar clientes: " + e.getMessage());
        }
    }

    private void cargarCalzados() {
        try {
            listaCalzados.setAll(calzadoDAO.listarTodos());
        } catch (PersistenciaException e) {
            lblMensaje.setText("Error al cargar pedidos: " + e.getMessage());
        }
    }

    private void mostrarDetalle(Calzado calzado) {
        if (calzado == null) {
            lblDetallePrecio.setText("$0");
            lblDetalleGarantia.setText("- meses");
            return;
        }

        //habilita paneldatos y estado
        panelDatos.setDisable(false);
        cmbEstado.setDisable(false);

        txtCodigo.setText(calzado.getCodigo());
        txtCodigo.setDisable(true);
        cmbTipo.setValue(calzado.getTipo());
        cmbTipo.setDisable(true);
        cmbEstado.setValue(calzado.getEstado());
        cmbMarca.setValue(calzado.getMarca());
        spnTalla.getValueFactory().setValue(calzado.getTalla());
        cmbColor.setValue(calzado.getColor());
        cmbMaterial.setValue(calzado.getMaterial());
        cmbCliente.setValue(calzado.getCliente());

        if (calzado instanceof Zapatilla z) {
            cmbTipoUso.setValue(z.getTipoUso());
            cmbAmortiguacion.setValue(z.getAmortiguacion());

        } else if (calzado instanceof ZapatoFormal zf) {
            cmbTipoCierre.setValue(zf.getTipoCierre());
            spnAlturaTaco.getValueFactory().setValue(zf.getAlturaTaco());

        } else if (calzado instanceof Bota b) {
            cmbAlturaCana.setValue(b.getAlturaCana());
            chkImpermeable.setSelected(b.isImpermeable());
        }

        lblDetallePrecio.setText("$" + formatearPrecio(calzado.calculoTotal()));
        if (calzado instanceof Garantia g) {
            lblDetalleGarantia.setText(g.calcularMesesGarantia() + " meses");

        } else {
            lblDetalleGarantia.setText("Sin garantía");
        }
    }

    private String formatearPrecio(double precio) {
        return String.format("%,.0f", precio).replace(',', '.');
    }

    private void buscarCalzado() {

        String codigo = txtBuscarCodigo.getText().trim().toLowerCase();
        String cliente = txtBuscarCliente.getText().trim().toLowerCase();
        String tipo = cmbFiltroTipo.getValue();
        String estado = cmbFiltroEstado.getValue();
        String marca = cmbFiltroMarca.getValue();

        ObservableList<Calzado> filtrados = FXCollections.observableArrayList();

        for (Calzado c : listaCalzados) {
            boolean listoCodigo = codigo.isEmpty() || c.getCodigo().toLowerCase().contains(codigo);
            String datosCliente = (c.getCliente().getRut() + " " + c.getCliente().getNombres() + " " + c.getCliente().getApellidoPaterno()).toLowerCase();
            boolean listoCliente = cliente.isEmpty() || datosCliente.contains(cliente);
            boolean listoTipo = tipo == null || tipo.equals("Todos") || c.getTipo().equals(tipo);
            boolean listoEstado = estado == null || estado.equals("Todos") || c.getEstado().equals(estado);
            boolean listoMarca = marca == null || marca.equals("Todos") || c.getMarca().equals(marca);

            if (listoCodigo && listoCliente && listoTipo && listoEstado && listoMarca) {
                filtrados.add(c);
            }
        }

        tblCalzados.setItems(filtrados);
        lblMensaje.setText("Pedidos encontrados: " + filtrados.size());
    }

    private void limpiarFiltros() {

        txtBuscarCodigo.clear();
        txtBuscarCliente.clear();
        cmbFiltroTipo.setValue(null);
        cmbFiltroEstado.setValue(null);
        cmbFiltroMarca.setValue(null);
        tblCalzados.setItems(listaCalzados);
        lblMensaje.setText("Filtros limpiados.");
    }

    private void mostrarPorTipo(String tipo) {

        boolean esZapatilla = "Zapatilla".equals(tipo);
        boolean esFormal = "ZapatoFormal".equals(tipo);
        boolean esBota = "Bota".equals(tipo);

        panelZapatilla.setVisible(esZapatilla);
        panelZapatilla.setManaged(esZapatilla);

        panelFormal.setVisible(esFormal);
        panelFormal.setManaged(esFormal);

        panelBota.setVisible(esBota);
        panelBota.setManaged(esBota);
    }

    private void crearCalzado() {

        try {
            String tipo = cmbTipo.getValue();
            if (tipo == null) {
                lblMensaje.setText("Error: Seleccione el tipo de calzado.");
                return;
            }

            Calzado nuevo;
            if (tipo.equals("Zapatilla")) {
                nuevo = new Zapatilla(
                        txtCodigo.getText(), cmbEstado.getValue(), cmbMarca.getValue(),
                        cmbMaterial.getValue(), cmbColor.getValue(), spnTalla.getValue(),
                        cmbCliente.getValue(), cmbTipoUso.getValue(), cmbAmortiguacion.getValue()
                );
            } else if (tipo.equals("ZapatoFormal")) {
                nuevo = new ZapatoFormal(
                        txtCodigo.getText(), cmbEstado.getValue(), cmbMarca.getValue(),
                        cmbMaterial.getValue(), cmbColor.getValue(), spnTalla.getValue(),
                        cmbCliente.getValue(), cmbTipoCierre.getValue(), spnAlturaTaco.getValue()
                );
            } else {
                nuevo = new Bota(
                        txtCodigo.getText(), cmbEstado.getValue(), cmbMarca.getValue(),
                        cmbMaterial.getValue(), cmbColor.getValue(), spnTalla.getValue(),
                        cmbCliente.getValue(), cmbAlturaCana.getValue(), chkImpermeable.isSelected()
                );
            }

            for (Calzado c : listaCalzados) {
                if (c.getCodigo().equalsIgnoreCase(nuevo.getCodigo())) {
                    lblMensaje.setText("Error: Ya existe un pedido con el código " + nuevo.getCodigo());
                    return;
                }
            }

            //agrega a la base de datos
            calzadoDAO.guardar(nuevo);
            cargarCalzados();
            limpiarFormulario();
            lblMensaje.setText("Pedido " + nuevo.getCodigo() + " registrado correctamente.");

        } catch (IllegalArgumentException | PersistenciaException e) {
            lblMensaje.setText("Error: " + e.getMessage());
        }
    }

    private void editarCalzado() {

        Calzado seleccionado = tblCalzados.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            lblMensaje.setText("Seleccione un pedido de la tabla para editar.");
            return;
        }

        try {
            seleccionado.setEstado(cmbEstado.getValue());
            seleccionado.setMarca(cmbMarca.getValue());
            seleccionado.setTalla(spnTalla.getValue());
            seleccionado.setColor(cmbColor.getValue());
            seleccionado.setMaterial(cmbMaterial.getValue());
            seleccionado.setCliente(cmbCliente.getValue());

            if (seleccionado instanceof Zapatilla z) {
                z.setTipoUso(cmbTipoUso.getValue());
                z.setAmortiguacion(cmbAmortiguacion.getValue());
            } else if (seleccionado instanceof ZapatoFormal zf) {
                zf.setTipoCierre(cmbTipoCierre.getValue());
                zf.setAlturaTaco(spnAlturaTaco.getValue());
            } else if (seleccionado instanceof Bota b) {
                b.setAlturaCana(cmbAlturaCana.getValue());
                b.setImpermeable(chkImpermeable.isSelected());
            }

            //edita en la base de datos
            calzadoDAO.actualizar(seleccionado);
            tblCalzados.refresh();
            mostrarDetalle(seleccionado);
            lblMensaje.setText("Pedido " + seleccionado.getCodigo() + " actualizado.");
        } catch (IllegalArgumentException | PersistenciaException e) {
            lblMensaje.setText("Error: " + e.getMessage());
        }
    }

    private void eliminarCalzado() {

        Calzado seleccionado = tblCalzados.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            lblMensaje.setText("Seleccione un pedido de la tabla para eliminar.");
            return;
        }

        //elimina en la base de datos
        try {
            calzadoDAO.eliminar(seleccionado.getCodigo());
            cargarCalzados();
            limpiarFormulario();
            lblMensaje.setText("Pedido " + seleccionado.getCodigo() + " eliminado.");

        }catch (PersistenciaException e) {
            lblMensaje.setText("Error: " + e.getMessage());
        }
    }

    private void limpiarFormulario() {
        txtCodigo.clear();
        txtCodigo.setDisable(false);
        cmbTipo.setValue(null);
        cmbTipo.setDisable(false);
        cmbEstado.setValue(null);
        cmbMarca.setValue(null);
        spnTalla.getValueFactory().setValue(30);
        cmbColor.setValue(null);
        cmbMaterial.setValue(null);
        cmbCliente.setValue(null);

        cmbTipoUso.setValue(null);
        cmbAmortiguacion.setValue(null);
        cmbTipoCierre.setValue(null);
        spnAlturaTaco.getValueFactory().setValue(1);
        cmbAlturaCana.setValue(null);
        chkImpermeable.setSelected(false);

        lblDetallePrecio.setText("$0");
        lblDetalleGarantia.setText("- meses");
        tblCalzados.getSelectionModel().clearSelection();

        panelDatos.setDisable(true);
    }
}
