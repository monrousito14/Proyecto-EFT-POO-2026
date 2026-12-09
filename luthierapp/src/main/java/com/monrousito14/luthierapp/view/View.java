package com.monrousito14.luthierapp.view;

import javafx.scene.layout.BorderPane;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.control.Button;
import javafx.geometry.Pos;


import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;

public class View {

    private BorderPane root;
    
    public View() {
        this.root = new BorderPane();

        Label titulo = new Label  ("Taller de Lutheria Reloncavi");
        Label subtitulo = new Label ("Gestion de Instrumentos");

        VBox header = new VBox (5);
        header.getChildren().addAll(titulo, subtitulo);

        header.setStyle(

            "-fx-background-color: #1E385B;" +
            "-fx-padding: 20px;" +
            "-fx-border-color: transparent transparent #E5B33D transparent;" +
            "-fx-border-width: 0 0 4 0;"

        );

        titulo.setStyle(

            "-fx-text-fill: white;" +
            "-fx-font-size: 22px;" +
            "-fx-font-weight: bold;" 

        );

        subtitulo.setStyle(

            "-fx-text-fill: white;" +
            "-fx-font-size: 13px;" 

        );

        root.setTop(header);

        Label tituloSeccion = new Label ("Instrumentos Registrados");

        TextField buscador = new TextField();
        buscador.setPromptText("Buscar por codigo, marca, modelo o musico...");

        VBox contenido = new VBox (15);
        contenido.getChildren().addAll(tituloSeccion, buscador);

        contenido.setStyle(

            "-fx-background-color: #F1F2F5;" +
            "-fx-padding: 25px;"
        );

        tituloSeccion.setStyle(

            "-fx-font-size: 20px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #1E385B;"
        );

        buscador.setStyle(

            "-fx-background-color: white;" +
            "-fx-pref-height: 35px;"
        );

        TableView <String> tablaInstrumentos = new TableView<>();

        TableColumn <String, String> colCodigo = new TableColumn <>("Codigo");
        TableColumn <String, String> colTipo = new TableColumn <>("Tipo");
        TableColumn <String, String> colMarca = new TableColumn <>("Marca");
        TableColumn <String, String> colModelo = new TableColumn <>("Modelo");
        TableColumn <String, String> colMusico = new TableColumn <>("Musico");
        TableColumn <String, String> colEstado = new TableColumn <>("Estado");
        TableColumn <String, String> colCosto = new TableColumn <>("Costo");

        tablaInstrumentos.getColumns().addAll (colCodigo, colTipo, colMarca, colModelo, colMusico, colEstado, colCosto);

        tablaInstrumentos.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);

        tablaInstrumentos.setPrefHeight(300);

        contenido.getChildren().add(tablaInstrumentos);

        root.setCenter(contenido);

        Label cantidad = new Label ("Instrumentos Registrados: 0");
        Label costoTotal = new Label ("Costo total: $0");
 
        VBox indicadores = new VBox (8);
        indicadores.getChildren().addAll(cantidad, costoTotal);

        indicadores.setStyle(

            "-fx-background-color: white;" +
            "-fx-padding: 15px;" 
        );

        cantidad.setStyle(

            "-fx-text-fill: #1E385B;" +
            "-fx-font-size: 14px;" +
            "-fx-font-weight: bold;"
        );

        costoTotal.setStyle(

            "-fx-text-fill: #1E385B;" +
            "-fx-font-size: 14px;" +
            "-fx-font-weight: bold;"
        );

        Button btnNuevo = new Button ("Nuevo");
        Button btnEditar = new Button ("Editar");
        Button btnEliminar = new Button ("Eliminar");

        HBox botones = new HBox (10);
        botones.getChildren().addAll(btnNuevo, btnEditar, btnEliminar);

        btnNuevo.setStyle(

            "-fx-background-color: #1E385B;" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 10 20;"
        );

        btnEditar.setStyle(

            "-fx-background-color: #E5B33D;" +
            "-fx-text-fill: #1E385B;" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 10 20;"
        );

        btnEliminar.setStyle(

            "-fx-background-color: #B83A3A;" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 10 20;"
        );

        HBox inferior = new HBox(30);

        inferior.setAlignment(Pos.CENTER_LEFT);
        inferior.getChildren().addAll(indicadores, botones);

        inferior.setStyle(

            "-fx-background-color: white;" +
            "-fx-padding: 15px;" +
            "-fx-border-color: #D5D8DE transparent transparent transparent;"
        );

        root.setBottom(inferior);
    }

    public BorderPane getRoot() {

        return root;

    }
    
    
}
