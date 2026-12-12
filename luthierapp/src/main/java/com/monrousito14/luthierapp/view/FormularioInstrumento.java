package com.monrousito14.luthierapp.view;

import com.monrousito14.luthierapp.controller.InstrumentoController;

import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.ComboBox;

public class FormularioInstrumento {

    private VBox root;

    private TextField txtCodigo;
    private TextField txtMarca;
    private TextField txtModelo;
    private TextField txtAnioFabricacion;
    private TextField txtCosto;

    private TextField txtCuerdas;
    private TextField txtTipoGuitarra;

    private TextField txtTeclas;
    private TextField txtAccion;

    private TextField txtPiezas;
    private TextField txtParche;

    private Button btnRegistrar;

    private ComboBox <String> cmbTipo;

    private InstrumentoController controller;

    public FormularioInstrumento(InstrumentoController controller) {

        this.controller = controller;

        root = new VBox(10);

        Label titulo = new Label("Registrar Instrumento");

        Label lblCodigo = new Label("Codigo: ");
        txtCodigo = new TextField();

        Label lblMarca = new Label("Marca: ");
        txtMarca = new TextField();

        Label lblModelo = new Label("Modelo: ");
        txtModelo = new TextField();

        Label lblAnio = new Label("Año de fabricacion: ");
        txtAnioFabricacion = new TextField();

        Label lblCosto = new Label("Costo base: ");
        txtCosto = new TextField();

        Label lblTipo = new Label("Tipo de instrumento: ");

        cmbTipo = new ComboBox<>();

        VBox camposEspecificos = new VBox(10);

        btnRegistrar = new Button("Registrar instrumento");

        cmbTipo.getItems().addAll("Guitarra", "Teclado", "Percusion");

        root.getChildren().addAll(titulo, lblCodigo, txtCodigo, lblMarca, txtMarca, lblModelo, txtModelo, lblAnio, txtAnioFabricacion, lblCosto, txtCosto, lblTipo, cmbTipo, camposEspecificos, btnRegistrar);

        cmbTipo.setOnAction(e -> {

            camposEspecificos.getChildren().clear();

            String tipoSeleccionado = cmbTipo.getValue();

            if (tipoSeleccionado == null) {
                return;
            }

            else if (tipoSeleccionado.equals("Guitarra")) {

                Label lblCuerdas = new Label("Cantidad de cuerdas: ");
                txtCuerdas = new TextField();

                Label lblTipoGuitarra = new Label("Tipo de guitarra: ");
                txtTipoGuitarra = new TextField();

                camposEspecificos.getChildren().addAll(lblCuerdas, txtCuerdas, lblTipoGuitarra, txtTipoGuitarra);
            } 
            
            else if (tipoSeleccionado.equals("Teclado")) {

                Label lblTeclas = new Label("Cantidad de teclas: ");
                txtTeclas = new TextField();

                Label lblAccion = new Label("Tipo de accion: ");
                txtAccion = new TextField();

                camposEspecificos.getChildren().addAll(lblTeclas, txtTeclas, lblAccion, txtAccion);
 
            } 
            
            else if (tipoSeleccionado.equals("Percusion")) {

                Label lblPiezas = new Label("Cantidad de piezas: ");
                txtPiezas = new TextField();

                Label lblParche = new Label("Tipo de parche: ");
                txtParche = new TextField();

                camposEspecificos.getChildren().addAll(lblPiezas, txtPiezas, lblParche, txtParche);

            }
        });
    }

    public VBox getRoot () {

        return root;
    }
    
}
