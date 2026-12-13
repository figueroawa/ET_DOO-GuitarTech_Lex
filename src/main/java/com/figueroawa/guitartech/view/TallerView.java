package com.figueroawa.guitartech.view;

import java.util.ArrayList;

import com.figueroawa.guitartech.controller.ClienteController;
import com.figueroawa.guitartech.controller.InstrumentoController;
import com.figueroawa.guitartech.model.Cliente;
import com.figueroawa.guitartech.model.Guitarra;
import com.figueroawa.guitartech.model.Instrumento;
import com.figueroawa.guitartech.model.Percusion;
import com.figueroawa.guitartech.model.Teclado;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.util.Callback;

public class TallerView {
    private InstrumentoController controller;
    private ClienteController clienteController;
    private ClienteView clienteView;
    private ArrayList<Cliente> listaClientes;
    private TableView<Instrumento> tablaInstrumentos;

    // Controles formulario
    private ComboBox<String> cmbTipo;
    private TextField txtClienteId;
    private TextField txtCodigo;
    private TextField txtMarca;
    private TextField txtModelo;
    private ComboBox<String> cmbEstado;
    private ComboBox<String> cmbCondicion;
    private TextField txtTarifa;

    // Controles exclusivos de Guitarra
    private VBox panelGuitarra;
    private TextField txtCantidadCuerdas;
    private CheckBox chkCambioCuerdas;

    // Controles exclusivos de Teclado
    private VBox panelTeclado;
    private TextField txtCantidadTeclas;
    private CheckBox chkTeclasPesadas;

    // Controles exclusivos de Percusion
    private VBox panelPercusion;
    private ComboBox<String> cmbTipoPercusion;
    private TextField txtDiametro;

    private Label lblEstado;

    // Guarda ID de la fila seleccionada en la tabla, sin selección es -1
    private int idSeleccionado = -1;

    // Guarda tipo de la fila seleccionada
    // Se usa para comparar con ComboBox y prevenir cambios de tipo
    private String tipoEnFila;

    // Guarda diasEnTaller de la fila seleccionada en la tabla
    // Se usa para mantener el valor al actualizar un objeto
    private String diasEnTallerString;

    public TallerView() {
        this.controller = new InstrumentoController();
        this.clienteController = new ClienteController();
        this.clienteView = new ClienteView();
    }

    public Scene crearEscena() {
        VBox panelTabla = crearPanelTabla();
        VBox panelFormulario = crearPanelFormulario();

        HBox.setHgrow(panelTabla, Priority.ALWAYS);

        HBox rootInstrumentos = new HBox(20, panelFormulario, panelTabla);
        rootInstrumentos.setPadding(new Insets(15));

        cargarDatosEnTabla();

        Tab tabInstrumentos = new Tab("Instrumentos", rootInstrumentos);

        Tab tabCliente = new Tab("Clientes", clienteView.crearPanel());

        tabInstrumentos.setClosable(false);
        tabCliente.setClosable(false);

        TabPane root = new TabPane(tabInstrumentos, tabCliente);

        root.getSelectionModel().selectedItemProperty().addListener((obs, anterior, seleccionada) -> {
            limpiarFormulario();
            cargarDatosEnTabla();
        });

        return new Scene(root, 1280, 720);
    }

    public VBox crearPanelFormulario() {
        Label lblTitulo = new Label("GuitarTech Lex");
        lblTitulo.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Label lblSubtitulo = new Label("Gestión de Instrumentos en Taller");
        lblSubtitulo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        // ComboBox Tipo
        cmbTipo = new ComboBox<>();
        cmbTipo.getItems().addAll("Guitarra", "Teclado", "Percusión");
        cmbTipo.setValue("Guitarra");
        cmbTipo.setMaxWidth(Double.MAX_VALUE);

        // TextField ID Cliente
        txtClienteId = new TextField();
        txtClienteId.setPromptText("Ej: 1");

        // TextField Código
        txtCodigo = new TextField();
        txtCodigo.setPromptText("Ej: 123 (Se guarda como LTH-123)");

        // TextField Marca
        txtMarca = new TextField();
        txtMarca.setPromptText("Ej: Fender");

        // TextField Modelo
        txtModelo = new TextField();
        txtModelo.setPromptText("Ej: Telecaster");

        // ComboBox Estado
        cmbEstado = new ComboBox<>();
        cmbEstado.getItems().addAll("Recibido", "En diagnóstico", "En reparación", "Listo para entrega", "Entregado");
        cmbEstado.setValue("Recibido");
        cmbEstado.setMaxWidth(Double.MAX_VALUE);

        // ComboBox Condición
        cmbCondicion = new ComboBox<>();
        cmbCondicion.getItems().addAll("Buena", "Regular", "Dañado");
        cmbCondicion.setValue("Buena");
        cmbCondicion.setMaxWidth(Double.MAX_VALUE);

        // TextField Tarifa
        txtTarifa = new TextField();
        txtTarifa.setPromptText("Ej: 29990");

        //
        // Subpanel de Guitarra
        //
        txtCantidadCuerdas = new TextField();
        txtCantidadCuerdas.setPromptText("Ej: 6");
        chkCambioCuerdas = new CheckBox("Requiere cambio de cuerdas");

        panelGuitarra = new VBox(6, new Label("Cantidad de cuerdas:"), txtCantidadCuerdas, chkCambioCuerdas);

        //
        // Subpanel de Teclado
        //
        txtCantidadTeclas = new TextField();
        txtCantidadTeclas.setPromptText("Ej: 88");
        chkTeclasPesadas = new CheckBox("Tiene teclas pesadas");

        panelTeclado = new VBox(6, new Label("Cantidad de teclas:"), txtCantidadTeclas, chkTeclasPesadas);

        //
        // Subpanel de Percusion
        //
        txtDiametro = new TextField();
        txtDiametro.setPromptText("Ej: 35.56");

        cmbTipoPercusion = new ComboBox<>();
        cmbTipoPercusion.getItems().addAll("Batería", "Caja", "Bombo", "Timbal", "Congas");
        cmbTipoPercusion.setValue("Batería");
        cmbTipoPercusion.setMaxWidth(Double.MAX_VALUE);

        panelPercusion = new VBox(6, new Label("Diámetro:"), txtDiametro, new Label("Tipo de percusión:"),
                cmbTipoPercusion);

        // Actualizar visibilidad al crear el formulario y cada vez que se clickea el
        // ComboBox
        actualizarVisibilidadTipo();
        cmbTipo.setOnAction(e -> actualizarVisibilidadTipo());

        // Botones de acción
        Button btnGuardar = new Button("Guardar");
        Button btnActualizar = new Button("Actualizar");
        Button btnEliminar = new Button("Eliminar");
        Button btnLimpiar = new Button("Limpiar");

        btnGuardar.setOnAction(e -> accionGuardar());
        btnActualizar.setOnAction(e -> accionActualizar());
        btnEliminar.setOnAction(e -> accionEliminar());
        btnLimpiar.setOnAction(e -> {
            limpiarFormulario();
            lblEstado.setText("Formulario limpiado correctamente.");
        });

        HBox filaBotones = new HBox(8, btnGuardar, btnActualizar, btnEliminar, btnLimpiar);

        // Label de estado: se utiliza después de una acción
        lblEstado = new Label("");
        lblEstado.setWrapText(true);

        VBox panel = new VBox(8, lblTitulo, lblSubtitulo,
                new Label("Tipo de instrumento:"), cmbTipo,
                new Label("ID del cliente:"), txtClienteId,
                new Label("Código:"), txtCodigo,
                new Label("Marca:"), txtMarca,
                new Label("Modelo:"), txtModelo,
                new Label("Estado del trabajo:"), cmbEstado,
                new Label("Condición del instrumento:"), cmbCondicion,
                new Label("Tarifa base:"), txtTarifa,
                panelGuitarra, panelTeclado, panelPercusion, filaBotones, lblEstado);
        panel.setPrefWidth(330);
        panel.setMinWidth(330);
        return panel;

    }

    public VBox crearPanelTabla() {
        Label lblSubtitulo = new Label("Instrumentos registrados en el taller");
        lblSubtitulo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        tablaInstrumentos = new TableView<>();

        // Columnas
        TableColumn<Instrumento, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colId.setPrefWidth(50);

        TableColumn<Instrumento, String> colCodigo = new TableColumn<>("Código");
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colCodigo.setPrefWidth(70);

        TableColumn<Instrumento, String> colTipo = new TableColumn<>("Tipo");
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colTipo.setPrefWidth(120);

        TableColumn<Instrumento, String> colMarca = new TableColumn<>("Marca");
        colMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
        colMarca.setPrefWidth(120);

        TableColumn<Instrumento, String> colModelo = new TableColumn<>("Modelo");
        colModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
        colModelo.setPrefWidth(120);

        TableColumn<Instrumento, String> colEstadoTrabajo = new TableColumn<>("Estado del trabajo");
        colEstadoTrabajo.setCellValueFactory(new PropertyValueFactory<>("estadoTrabajo"));
        colEstadoTrabajo.setPrefWidth(150);

        // Requisito de interfaz gráfica 1: Diferenciación visual por estado en la tabla
        // La celda "Estado del trabajo" cambia su color fondo según su valor
        // https://es.stackoverflow.com/questions/107798/cambiar-color-de-filas-en-tableview-javafx-segun-su-valor
        colEstadoTrabajo
                .setCellFactory(new Callback<TableColumn<Instrumento, String>, TableCell<Instrumento, String>>() {
                    @Override
                    public TableCell<Instrumento, String> call(TableColumn<Instrumento, String> tablecolumn) {
                        return new TableCell<Instrumento, String>() {
                            @Override
                            protected void updateItem(String item, boolean empty) {
                                super.updateItem(item, empty);

                                if (empty || item == null) {
                                    setText(null);
                                    setStyle("");
                                    return;
                                }

                                setText(item);
                                switch (item) {
                                    case "En diagnóstico":
                                        setStyle("-fx-background-color: orange");
                                        break;
                                    case "En reparación":
                                        setStyle("-fx-background-color: yellow;");
                                        break;
                                    case "Listo para entrega":
                                        setStyle("-fx-background-color: lightblue;");
                                        break;
                                    case "Entregado":
                                        setStyle("-fx-background-color: lightgreen;");
                                        break;
                                    default:
                                        setStyle("");
                                }
                            }
                        };
                    }
                });

        TableColumn<Instrumento, String> colCondicion = new TableColumn<>("Condición");
        colCondicion.setCellValueFactory(new PropertyValueFactory<>("condicion"));
        colCondicion.setPrefWidth(80);

        TableColumn<Instrumento, Integer> colDiasEnTaller = new TableColumn<>("Días en taller");
        colDiasEnTaller.setCellValueFactory(new PropertyValueFactory<>("diasEnTaller"));
        colDiasEnTaller.setPrefWidth(90);

        TableColumn<Instrumento, String> colTarifaBase = new TableColumn<>("Tarifa base");
        colTarifaBase.setCellValueFactory(new PropertyValueFactory<>("tarifaBaseSignoPeso"));
        colTarifaBase.setPrefWidth(90);

        TableColumn<Instrumento, Integer> colCantidadCuerdas = new TableColumn<>("Cantidad de cuerdas");
        colCantidadCuerdas.setCellValueFactory(new PropertyValueFactory<>("cantidadCuerdas"));
        colCantidadCuerdas.setPrefWidth(150);

        TableColumn<Instrumento, String> colRequiereCambioCuerdas = new TableColumn<>("Requiere cambio de cuerdas");
        colRequiereCambioCuerdas.setCellValueFactory(new PropertyValueFactory<>("requiereCambioCuerdasString"));
        colRequiereCambioCuerdas.setPrefWidth(210);

        TableColumn<Instrumento, Integer> colCantidadTeclas = new TableColumn<>("Cantidad de teclas");
        colCantidadTeclas.setCellValueFactory(new PropertyValueFactory<>("cantidadTeclas"));
        colCantidadTeclas.setPrefWidth(130);

        TableColumn<Instrumento, String> colTieneTeclasPesadas = new TableColumn<>("Tiene teclas pesadas");
        colTieneTeclasPesadas.setCellValueFactory(new PropertyValueFactory<>("tieneTeclasPesadasString"));
        colTieneTeclasPesadas.setPrefWidth(150);

        TableColumn<Instrumento, String> colTipoPercusion = new TableColumn<>("Tipo de percusión");
        colTipoPercusion.setCellValueFactory(new PropertyValueFactory<>("tipoPercusion"));
        colTipoPercusion.setPrefWidth(150);

        TableColumn<Instrumento, Double> colDiametroCm = new TableColumn<>("Diametro en cm");
        colDiametroCm.setCellValueFactory(new PropertyValueFactory<>("diametroCm"));
        colDiametroCm.setPrefWidth(120);

        // Datos del cliente
        TableColumn<Instrumento, Integer> colClienteId = new TableColumn<>("ID del cliente");
        colClienteId.setCellValueFactory(new PropertyValueFactory<>("clienteId"));
        colClienteId.setPrefWidth(80);

        TableColumn<Instrumento, String> colClienteRut = new TableColumn<>("RUT");
        colClienteRut.setCellValueFactory(new PropertyValueFactory<>("clienteRut"));
        colClienteRut.setPrefWidth(80);

        TableColumn<Instrumento, String> colClienteNombre = new TableColumn<>("Nombre");
        colClienteNombre.setCellValueFactory(new PropertyValueFactory<>("clienteNombreApellido"));
        colClienteNombre.setPrefWidth(150);

        TableColumn<Instrumento, String> colClienteTelefono = new TableColumn<>("Teléfono de contacto");
        colClienteTelefono.setCellValueFactory(new PropertyValueFactory<>("clienteTelefono"));
        colClienteTelefono.setPrefWidth(150);

        TableColumn<Instrumento, String> colClienteCorreo = new TableColumn<>("Correo electrónico");
        colClienteCorreo.setCellValueFactory(new PropertyValueFactory<>("clienteCorreo"));
        colClienteCorreo.setPrefWidth(150);

        tablaInstrumentos.getColumns().add(colId);
        tablaInstrumentos.getColumns().add(colCodigo);
        tablaInstrumentos.getColumns().add(colTipo);
        tablaInstrumentos.getColumns().add(colMarca);
        tablaInstrumentos.getColumns().add(colModelo);
        tablaInstrumentos.getColumns().add(colEstadoTrabajo);
        tablaInstrumentos.getColumns().add(colCondicion);
        tablaInstrumentos.getColumns().add(colDiasEnTaller);
        tablaInstrumentos.getColumns().add(colTarifaBase);
        tablaInstrumentos.getColumns().add(colCantidadCuerdas);
        tablaInstrumentos.getColumns().add(colRequiereCambioCuerdas);
        tablaInstrumentos.getColumns().add(colCantidadTeclas);
        tablaInstrumentos.getColumns().add(colTieneTeclasPesadas);
        tablaInstrumentos.getColumns().add(colTipoPercusion);
        tablaInstrumentos.getColumns().add(colDiametroCm);

        tablaInstrumentos.getColumns().add(colClienteId);
        tablaInstrumentos.getColumns().add(colClienteRut);
        tablaInstrumentos.getColumns().add(colClienteNombre);
        tablaInstrumentos.getColumns().add(colClienteTelefono);
        tablaInstrumentos.getColumns().add(colClienteCorreo);

        // Listener: obtiene ID de objeto seleccionado y rellena el formulario con datos
        // del objeto
        tablaInstrumentos.getSelectionModel().selectedItemProperty().addListener((obs, anterior, seleccionado) -> {
            if (seleccionado != null) {
                idSeleccionado = seleccionado.getId();
                txtClienteId.setText(Integer.toString(seleccionado.getClienteId()));
                txtCodigo.setText(seleccionado.getCodigo().substring(seleccionado.getCodigo().length() - 3));
                cmbTipo.setValue(seleccionado.getTipo());
                txtMarca.setText(seleccionado.getMarca());
                txtModelo.setText(seleccionado.getModelo());
                cmbEstado.setValue(seleccionado.getEstadoTrabajo());
                cmbCondicion.setValue(seleccionado.getCondicion());
                txtTarifa.setText(Integer.toString(seleccionado.getTarifaBase()));

                tipoEnFila = seleccionado.getTipo();
                diasEnTallerString = Integer.toString(seleccionado.getDiasEnTaller());

                if (seleccionado instanceof Guitarra g) {
                    txtCantidadCuerdas.setText("" + g.getCantidadCuerdas());
                    chkCambioCuerdas.setSelected(g.isRequiereCambioCuerdas());
                } else if (seleccionado instanceof Teclado t) {
                    txtCantidadTeclas.setText("" + t.getCantidadTeclas());
                    chkTeclasPesadas.setSelected(t.isTieneTeclasPesadas());
                } else if (seleccionado instanceof Percusion p) {
                    cmbTipoPercusion.setValue(p.getTipoPercusion());
                    txtDiametro.setText("" + p.getDiametroCm());
                }

            }
        });

        VBox.setVgrow(tablaInstrumentos, Priority.ALWAYS);
        return new VBox(10, lblSubtitulo, tablaInstrumentos);

    }

    public void cargarDatosEnTabla() {
        cargarDatosClientes();
        ObservableList<Instrumento> datos = FXCollections.observableArrayList(controller.obtenerInstrumentos());
        if (datos.isEmpty()) {
            lblEstado.setText(
                    "Error: No se encontraron datos en la tabla. Verifica que la conexión SQL funcione correctamente.");
        }
        tablaInstrumentos.setItems(datos);
    }

    public void cargarDatosClientes() {
        listaClientes = clienteController.obtenerClientes();
    }

    // Cambia la visibilidad de los subpaneles según corresponda
    public void actualizarVisibilidadTipo() {
        switch (cmbTipo.getValue()) {
            case "Guitarra":
                panelGuitarra.setVisible(true);
                panelGuitarra.setManaged(true);
                panelTeclado.setVisible(false);
                panelTeclado.setManaged(false);
                panelPercusion.setVisible(false);
                panelPercusion.setManaged(false);
                break;

            case "Teclado":
                panelGuitarra.setVisible(false);
                panelGuitarra.setManaged(false);
                panelTeclado.setVisible(true);
                panelTeclado.setManaged(true);
                panelPercusion.setVisible(false);
                panelPercusion.setManaged(false);
                break;

            case "Percusión":
                panelGuitarra.setVisible(false);
                panelGuitarra.setManaged(false);
                panelTeclado.setVisible(false);
                panelTeclado.setManaged(false);
                panelPercusion.setVisible(true);
                panelPercusion.setManaged(true);
                break;
        }
    }

    private void limpiarFormulario() {
        idSeleccionado = -1;
        cmbTipo.setValue("Guitarra");
        actualizarVisibilidadTipo();
        txtClienteId.clear();
        txtCodigo.clear();
        txtMarca.clear();
        txtModelo.clear();
        cmbEstado.setValue("Recibido");
        cmbCondicion.setValue("Buena");
        txtTarifa.clear();
        txtCantidadCuerdas.clear();
        chkCambioCuerdas.setSelected(false);
        txtCantidadTeclas.clear();
        chkTeclasPesadas.setSelected(false);
        txtDiametro.clear();
        cmbTipoPercusion.setValue("Batería");
        tablaInstrumentos.getSelectionModel().clearSelection();
        tipoEnFila = null;
        diasEnTallerString = null;
    }

    private void accionGuardar() {
        boolean exito = false;
        String tipo = cmbTipo.getValue();

        switch (tipo) {
            case "Guitarra":
                String requiereCambioCuerdasString = new String("n");
                if (chkCambioCuerdas.isSelected()) {
                    requiereCambioCuerdasString = new String("s");
                }
                exito = controller.registrarInstrumento(listaClientes, txtClienteId.getText(), txtCodigo.getText(),
                        "Guitarra", txtMarca.getText(),
                        txtModelo.getText(), cmbEstado.getValue(), cmbCondicion.getValue(), "0", txtTarifa.getText(),
                        txtCantidadCuerdas.getText(), requiereCambioCuerdasString);
                break;
            case "Teclado":
                String tieneTeclasPesadasString = new String("n");
                if (chkTeclasPesadas.isSelected()) {
                    tieneTeclasPesadasString = new String("s");
                }
                exito = controller.registrarInstrumento(listaClientes, txtClienteId.getText(), txtCodigo.getText(),
                        "Teclado", txtMarca.getText(),
                        txtModelo.getText(), cmbEstado.getValue(), cmbCondicion.getValue(), "0", txtTarifa.getText(),
                        txtCantidadTeclas.getText(), tieneTeclasPesadasString);
                break;
            case "Percusión":
                exito = controller.registrarInstrumento(listaClientes, txtClienteId.getText(), txtCodigo.getText(),
                        "Percusión", txtMarca.getText(),
                        txtModelo.getText(), cmbEstado.getValue(), cmbCondicion.getValue(), "0", txtTarifa.getText(),
                        cmbTipoPercusion.getValue(), txtDiametro.getText());
                break;
        }

        if (exito) {
            limpiarFormulario();
            cargarDatosEnTabla();
            lblEstado.setText("Instrumento registrado correctamente en el taller.");
        } else {
            lblEstado.setText("Error: Por favor llena todos los campos con datos válidos.");
        }
    }

    private void accionActualizar() {
        boolean exito = false;
        String tipo = cmbTipo.getValue();

        if (idSeleccionado == -1) {
            lblEstado.setText("Selecciona primero un instrumento en la tabla.");
            return;
        }

        // Comprueba que el tipo en el ComboBox y el tipo del objeto seleccionado
        // coinciden para prevenir cambios de tipo
        if (!tipo.equals(tipoEnFila)) {
            lblEstado.setText("Error: No puedes cambiar el tipo de un instrumento. Crea un registro nuevo.");
            return;
        }

        switch (tipo) {
            case "Guitarra":
                String requiereCambioCuerdasString = new String("n");
                if (chkCambioCuerdas.isSelected()) {
                    requiereCambioCuerdasString = new String("s");
                }
                exito = controller.actualizarInstrumento(listaClientes, idSeleccionado, txtClienteId.getText(),
                        txtCodigo.getText(), "Guitarra",
                        txtMarca.getText(),
                        txtModelo.getText(), cmbEstado.getValue(), cmbCondicion.getValue(), diasEnTallerString,
                        txtTarifa.getText(),
                        txtCantidadCuerdas.getText(), requiereCambioCuerdasString);
                break;
            case "Teclado":
                String tieneTeclasPesadasString = new String("n");
                if (chkTeclasPesadas.isSelected()) {
                    tieneTeclasPesadasString = new String("s");
                }
                exito = controller.actualizarInstrumento(listaClientes, idSeleccionado, txtClienteId.getText(),
                        txtCodigo.getText(), "Teclado",
                        txtMarca.getText(),
                        txtModelo.getText(), cmbEstado.getValue(), cmbCondicion.getValue(), diasEnTallerString,
                        txtTarifa.getText(),
                        txtCantidadTeclas.getText(), tieneTeclasPesadasString);
                break;
            case "Percusión":
                exito = controller.actualizarInstrumento(listaClientes, idSeleccionado, txtClienteId.getText(),
                        txtCodigo.getText(), "Percusión",
                        txtMarca.getText(),
                        txtModelo.getText(), cmbEstado.getValue(), cmbCondicion.getValue(), diasEnTallerString,
                        txtTarifa.getText(),
                        cmbTipoPercusion.getValue(), txtDiametro.getText());
                break;
        }

        if (exito) {
            lblEstado.setText("Instrumento ID #" + idSeleccionado + " actualizado.");
            limpiarFormulario();
            cargarDatosEnTabla();
        } else {
            lblEstado.setText("Error al actualizar los datos.");
        }

    }

    private void accionEliminar() {
        if (idSeleccionado == -1) {
            lblEstado.setText("Selecciona primero un instrumento en la tabla.");
            return;
        }

        boolean exito = controller.eliminarInstrumento(idSeleccionado);

        if (exito) {
            lblEstado.setText("Instrumento ID #" + idSeleccionado + " eliminado del taller.");
            limpiarFormulario();
            cargarDatosEnTabla();
        } else {
            lblEstado.setText("Error al eliminar el instrumento ID #" + idSeleccionado + ". Consulta los registros de Oracle.");
        }
    }
}
