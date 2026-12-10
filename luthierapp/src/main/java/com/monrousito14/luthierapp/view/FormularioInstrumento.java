package com.monrousito14.luthierapp.view;

import javafx.scene.layout.VBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.ComboBox;

public class FormularioInstrumento {

    private VBox root;

    public FormularioInstrumento () {

        root = new VBox(10);

        Label titulo = new Label("Registrar Instrumento");

        Label lblCodigo = new Label("Codigo: ");
        TextField txtCodigo = new TextField();

        Label lblMarca = new Label("Marca: ");
        TextField txtMarca = new TextField();

        Label lblModelo = new Label("Modelo: ");
        TextField txtModelo = new TextField();

        Label lblAnio = new Label("Año de fabricacion: ");
        TextField txtAnio = new TextField();

        Label lblCosto = new Label("Costo base: ");
        TextField txtCosto = new TextField();

        Label lblTipo = new Label("Tipo de instrumento: ");

        ComboBox <String> cmbTipo = new ComboBox<>();

        VBox camposEspecificos = new VBox(10);

        cmbTipo.getItems().addAll("Guitarra", "Teclado", "Percusion");

        root.getChildren().addAll(titulo, lblCodigo, txtCodigo, lblMarca, txtMarca, lblModelo, txtModelo, lblAnio, txtAnio, lblCosto, txtCosto, lblTipo, cmbTipo, camposEspecificos);

        cmbTipo.setOnAction(e -> {

            camposEspecificos.getChildren().clear();

            String tipoSeleccionado = cmbTipo.getValue();

            if (tipoSeleccionado.equals("Guitarra")) {

                Label lblCuerdas = new Label("Cantidad de cuerdas: ");
                TextField txtCuerdas = new TextField();

                Label lblTipoGuitarra = new Label("Tipo de guitarra: ");
                TextField txtTipoGuitarra = new TextField();

                camposEspecificos.getChildren().addAll(lblCuerdas, txtCuerdas, lblTipoGuitarra, txtTipoGuitarra);
            } else if (tipoSeleccionado.equals("Teclado")) {

                Label lblTeclas = new Label("Cantidad de teclas: ");
                TextField txtTeclas = new TextField();

                Label lblAccion = new Label("Tipo de accion: ");
                TextField txtAccion = new TextField();

                camposEspecificos.getChildren().addAll(lblTeclas, txtTeclas, lblAccion, txtAccion);
 
            } else if (tipoSeleccionado.equals("Percusion")) {

                Label lblPiezas = new Label("Cantidad de piezas: ");
                TextField txtPiezas = new TextField();

                Label lblParche = new Label("Tipo de parche: ");
                TextField txtParche = new TextField();

                camposEspecificos.getChildren().addAll(lblPiezas, txtPiezas, lblParche, txtParche);

            }
        });
    }

    public VBox getRoot () {

        return root;
    }
    
}
