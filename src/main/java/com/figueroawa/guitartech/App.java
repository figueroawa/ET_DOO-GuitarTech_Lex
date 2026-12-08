package com.figueroawa.guitartech;

import com.figueroawa.guitartech.view.TallerView;

import javafx.application.Application;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        TallerView tallerView = new TallerView();

        primaryStage.setTitle("GuitarTech Lex: Gestión de Instrumentos en Taller");
        primaryStage.setScene(tallerView.crearEscena());
        primaryStage.show();

    }

    public static void main(String[] args) {
        launch(args);
    }
}
