package com.figueroawa.guitartech.view;

import com.figueroawa.guitartech.controller.ClienteController;
import com.figueroawa.guitartech.model.Cliente;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class ClienteView {
    private ClienteController controller;
    private TableView<Cliente> tablaClientes;

    // Controles Formulario
    private TextField txtRut;
    private TextField txtNombre;
    private TextField txtApellido;
    private TextField txtTelefono;
    private TextField txtCorreo;

    private Label lblEstado;

    // Guarda ID de la fila seleccionada en la tabla, sin selección es -1
    private int idSeleccionado = -1;

    public ClienteView() {
        this.controller = new ClienteController();
    }

    public HBox crearPanel() {

        VBox panelTabla = crearPanelTabla();
        VBox panelFormulario = crearPanelFormulario();

        HBox.setHgrow(panelTabla, Priority.ALWAYS);

        HBox root = new HBox(20, panelFormulario, panelTabla);
        root.setPadding(new Insets(15));

        cargarDatosEnTabla();

        return root;
    }

    public VBox crearPanelFormulario() {
        Label lblTitulo = new Label("GuitarTechLex");
        lblTitulo.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Label lblSubTitulo = new Label("Gestión de clientes");
        lblSubTitulo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        txtRut = new TextField();
        txtRut.setPromptText("Ej: 123456789 (Sin punto ni guión)");

        txtNombre = new TextField();
        txtNombre.setPromptText("Ej: Carlos");

        txtApellido = new TextField();
        txtApellido.setPromptText("Ej: Alberto");

        txtTelefono = new TextField();
        txtTelefono.setPromptText("Ej: +56912345678");

        txtCorreo = new TextField();
        txtCorreo.setPromptText("Ej: hachimakidev@gmail.com");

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

        VBox panel = new VBox(8, lblTitulo, lblSubTitulo,
                new Label("Rut"), txtRut,
                new Label("Nombre"), txtNombre,
                new Label("Apellido"), txtApellido,
                new Label("Télefono"), txtTelefono,
                new Label("Correo Electronico"), txtCorreo,
                filaBotones, lblEstado);

        panel.setPrefWidth(330);
        panel.setMinWidth(330);
        return panel;

    }

    public VBox crearPanelTabla() {
        Label lblSubTitulo = new Label("Clientes registrados en el taller");
        lblSubTitulo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        tablaClientes = new TableView<>();

        TableColumn<Cliente, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colId.setPrefWidth(50);

        TableColumn<Cliente, String> colRut = new TableColumn<>("Rut");
        colRut.setCellValueFactory(new PropertyValueFactory<>("rut"));
        colRut.setPrefWidth(120);

        TableColumn<Cliente, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colNombre.setPrefWidth(130);

        TableColumn<Cliente, String> colApellido = new TableColumn<>("Apellido");
        colApellido.setCellValueFactory(new PropertyValueFactory<>("apellido"));
        colApellido.setPrefWidth(130);

        TableColumn<Cliente, String> colTelefono = new TableColumn<>("Teléfono");
        colTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        colTelefono.setPrefWidth(130);

        TableColumn<Cliente, String> colCorreo = new TableColumn<>("Correo electrónico");
        colCorreo.setCellValueFactory(new PropertyValueFactory<>("correoElectronico"));
        colCorreo.setPrefWidth(130);

        tablaClientes.getColumns().add(colId);
        tablaClientes.getColumns().add(colNombre);
        tablaClientes.getColumns().add(colApellido);
        tablaClientes.getColumns().add(colRut);
        tablaClientes.getColumns().add(colTelefono);
        tablaClientes.getColumns().add(colCorreo);

        tablaClientes.getSelectionModel().selectedItemProperty().addListener((obs, anterior, seleccionado) -> {
            if (seleccionado != null) {
                idSeleccionado = seleccionado.getId();
                txtRut.setText(seleccionado.getRut());
                txtNombre.setText(seleccionado.getNombre());
                txtApellido.setText(seleccionado.getApellido());
                txtTelefono.setText(seleccionado.getTelefono());
                txtCorreo.setText(seleccionado.getCorreoElectronico());
            }

        });

        VBox.setVgrow(tablaClientes, Priority.ALWAYS);
        return new VBox(10, lblSubTitulo, tablaClientes);
    }

    public void cargarDatosEnTabla() {
        ObservableList<Cliente> datos = FXCollections.observableArrayList(controller.obtenerClientes());
        tablaClientes.setItems(datos);
        if (datos.isEmpty()) {
            lblEstado.setText(
                    "Error: No se encontraron clientes en la tabla. Verifica que la conexión SQL funcione correctamente.");
        }
    }

    private void limpiarFormulario() {
        idSeleccionado = -1;
        txtRut.clear();
        txtNombre.clear();
        txtApellido.clear();
        txtTelefono.clear();
        txtCorreo.clear();
        tablaClientes.getSelectionModel().clearSelection();
    }

    private void accionGuardar() {
        boolean exito = controller.registrarCliente(txtRut.getText(), txtNombre.getText(), txtApellido.getText(),
                txtTelefono.getText(), txtCorreo.getText());
        if (exito) {
            limpiarFormulario();
            cargarDatosEnTabla();
            lblEstado.setText("Cliente registrado correctamente");
        } else {
            lblEstado.setText("Error: Por favor llena todos los campos con datos válidos.");
        }
    }

    private void accionActualizar() {
        if (idSeleccionado == -1) {
            lblEstado.setText("Selecciona primero un cliente en la tabla.");
            return;
        }
        boolean exito = controller.actualizarCliente(idSeleccionado, txtRut.getText(), txtNombre.getText(),
                txtApellido.getText(), txtTelefono.getText(), txtCorreo.getText());
        if (exito) {
            lblEstado.setText("Cliente ID: #" + idSeleccionado + " actualizado correctamente");
            limpiarFormulario();
            cargarDatosEnTabla();
        } else {
            lblEstado.setText("Error al actualizar los datos del cliente ID: #" + idSeleccionado);
        }
    }

    private void accionEliminar() {
        if (idSeleccionado == -1) {
            lblEstado.setText("Selecciona primero un cliente en la tabla.");
            return;
        }
        boolean exito = controller.eliminarCliente(idSeleccionado);
        if (exito) {
            lblEstado.setText("Cliente eliminado");
            limpiarFormulario();
            cargarDatosEnTabla();
        } else {
            lblEstado.setText(
                    "Error al eliminar el cliente ID: #" + idSeleccionado + ". Consulta los registros de Oracle.");
        }
    }
}
