package com.figueroawa.guitartech.view;

import java.util.ArrayList;

import com.figueroawa.guitartech.model.Guitarra;
import com.figueroawa.guitartech.model.Instrumento;
import com.figueroawa.guitartech.model.Percusion;
import com.figueroawa.guitartech.model.Teclado;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class TallerView {
    private TableView<Instrumento> tablaInstrumentos;

    public Scene crearEscena() {
        VBox panelTabla = crearPanelTabla();
        VBox panelFormulario = crearPanelFormulario();

        HBox.setHgrow(panelTabla, Priority.ALWAYS);

        HBox root = new HBox(20, panelTabla, panelFormulario);
        root.setPadding(new Insets(15));

        cargarDatosEnTabla();

        return new Scene(root, 1200, 600);
    }

    public VBox crearPanelFormulario() {
        // TODO: crear el formulario
        Label placeholder = new Label("Placeholder formulario");
        VBox panelFormulario = new VBox(placeholder);
        panelFormulario.setMinWidth(180);
        
        return panelFormulario;
    }

    public VBox crearPanelTabla() {
        // TODO: añadir datos del cliente a la tabla
        Label lblSubtitulo = new Label("Instrumentos registrados en el taller");
        lblSubtitulo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        tablaInstrumentos = new TableView<>();

        TableColumn<Instrumento, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colId.setPrefWidth(50);

        TableColumn<Instrumento, String> colCodigo = new TableColumn<>("Código");
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colCodigo.setPrefWidth(70);

        TableColumn<Instrumento, String> colMarca = new TableColumn<>("Marca");
        colMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
        colMarca.setPrefWidth(120);

        TableColumn<Instrumento, String> colModelo = new TableColumn<>("Modelo");
        colModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
        colModelo.setPrefWidth(120);

        TableColumn<Instrumento, String> colEstadoTrabajo = new TableColumn<>("Estado del trabajo");
        colEstadoTrabajo.setCellValueFactory(new PropertyValueFactory<>("estadoTrabajo"));
        colEstadoTrabajo.setPrefWidth(150);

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

        tablaInstrumentos.getColumns().add(colId);
        tablaInstrumentos.getColumns().add(colCodigo);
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

        VBox.setVgrow(tablaInstrumentos, Priority.ALWAYS);
        return new VBox(10, lblSubtitulo, tablaInstrumentos);

    }

    public void cargarDatosEnTabla() {
        // TODO: conectar con controlador cuando esté listo

        // Datos placeholder para visualizar la tabla
        Guitarra guitarra = new Guitarra(1, "LTH-001", "Fender", "Telecaster", "Listo para entrega", "Buena", 2, 20000,
                6, true);
        Teclado teclado = new Teclado(2, "LTH-002", "Yamaha", "PSR-F52", "En reparación", "Regular", 3, 30000, 88,
                false);
        Percusion percusion = new Percusion(3, "LTH-003", "Tycoon", "TTI-1415-B", "En diagnóstico", "Dañado", 3, 25000,
                "Timbal", 35.56);

        ArrayList<Instrumento> lista = new ArrayList<>();
        lista.add(guitarra);
        lista.add(teclado);
        lista.add(percusion);

        ObservableList<Instrumento> datos = FXCollections.observableArrayList(lista);
        tablaInstrumentos.setItems(datos);

    }
}
