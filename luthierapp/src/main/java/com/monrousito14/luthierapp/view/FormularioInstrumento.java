package com.monrousito14.luthierapp.view;

import java.util.LinkedHashMap;
import java.util.Map;

import com.monrousito14.luthierapp.controller.InstrumentoController;
import com.monrousito14.luthierapp.model.Estado;
import com.monrousito14.luthierapp.model.Instrumento;
import com.monrousito14.luthierapp.model.Guitarra;
import com.monrousito14.luthierapp.model.Percusion;
import com.monrousito14.luthierapp.model.Teclado;
import com.monrousito14.luthierapp.model.Musico;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.ComboBox;
import java.text.Normalizer;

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

    private ComboBox <Musico> cmbMusico;

    private InstrumentoController controller;

    public FormularioInstrumento(InstrumentoController controller) {

        this.controller = controller;

        root = new VBox(10);

        Label titulo = new Label("Registrar Instrumento");

        Label lblCodigo = new Label("Codigo: ");
        txtCodigo = new TextField();
        txtCodigo.setPromptText("Ej: INS001");

        Label lblMarca = new Label("Marca: ");
        txtMarca = new TextField();
        txtMarca.setPromptText("Ej: Yamaha");

        Label lblModelo = new Label("Modelo: ");
        txtModelo = new TextField();
        txtModelo.setPromptText("Ej: F310");

        Label lblAnio = new Label("Año de fabricacion: ");
        txtAnioFabricacion = new TextField();
        txtAnioFabricacion.setPromptText("Ej: 2024");

        Label lblCosto = new Label("Costo base: ");
        txtCosto = new TextField();
        txtCosto.setPromptText("Ej: 100000");

        Label lblTipo = new Label("Tipo de instrumento: ");
        cmbTipo = new ComboBox<>();

        Label lblMusico = new Label("Musico: ");
        cmbMusico = new ComboBox<>();

        VBox camposEspecificos = new VBox(10);

        btnRegistrar = new Button("Registrar instrumento");

        cmbTipo.getItems().addAll("Guitarra", "Teclado", "Percusion");

        root.getChildren().addAll(titulo, lblCodigo, txtCodigo, lblMarca, txtMarca, lblModelo, txtModelo, lblAnio, txtAnioFabricacion, lblCosto, txtCosto, lblMusico, cmbMusico, lblTipo, cmbTipo, camposEspecificos, btnRegistrar);

        cmbTipo.setOnAction(e -> {

            camposEspecificos.getChildren().clear();

            String tipoSeleccionado = cmbTipo.getValue();

            if (tipoSeleccionado == null) {
                return;
            }

            else if (tipoSeleccionado.equals("Guitarra")) {

                Label lblCuerdas = new Label("Cantidad de cuerdas: ");
                txtCuerdas = new TextField();
                txtCuerdas.setPromptText("Ej: 6");

                Label lblTipoGuitarra = new Label("Tipo de guitarra: ");
                txtTipoGuitarra = new TextField();
                txtTipoGuitarra.setPromptText("Ej: Acústica");

                camposEspecificos.getChildren().addAll(lblCuerdas, txtCuerdas, lblTipoGuitarra, txtTipoGuitarra);
            } 
            
            else if (tipoSeleccionado.equals("Teclado")) {

                Label lblTeclas = new Label("Cantidad de teclas: ");
                txtTeclas = new TextField();
                txtTeclas.setPromptText("Ej: 61");

                Label lblAccion = new Label("Tipo de accion: ");
                txtAccion = new TextField();
                txtAccion.setPromptText("Ej: Semipesada");

                camposEspecificos.getChildren().addAll(lblTeclas, txtTeclas, lblAccion, txtAccion);
 
            } 
            
            else if (tipoSeleccionado.equals("Percusion")) {

                Label lblPiezas = new Label("Cantidad de piezas: ");
                txtPiezas = new TextField();
                txtPiezas.setPromptText("Ej: 5");

                Label lblParche = new Label("Tipo de parche: ");
                txtParche = new TextField();
                txtParche.setPromptText("Ej: Sintético");

                camposEspecificos.getChildren().addAll(lblPiezas, txtPiezas, lblParche, txtParche);

            }
        });

        btnRegistrar.setOnAction(e -> registrarInstrumento());
        cargarMusicos();
    }

    private void cargarMusicos(){

        try {
            
            Map<String, Musico> musicos = new LinkedHashMap<>();

            for (Instrumento instrumento : controller.listarInstrumentos()) {
                
                musicos.putIfAbsent(instrumento.getMusico().getRut(), instrumento.getMusico());
            }

            cmbMusico.getItems().setAll(musicos.values());
            cmbMusico.setPromptText(musicos.isEmpty() ? "No hay musicos disponibles" : "Seleccione un musico");
        }
        catch (RuntimeException e) {

            e.printStackTrace();
            mostrarMensaje(Alert.AlertType.ERROR, "No se pudieron cargar los musicos");
        }
    }

    private void registrarInstrumento(){

        try {
            
            Instrumento instrumento = crearInstrumento();

            if (controller.buscarInstrumento(instrumento.getCodigo()) != null) {
                
                throw new IllegalArgumentException("Ya existe un instrumento con el codigo " + instrumento.getCodigo());
            }

            if (controller.registrarInstrumento(instrumento)) {
                
                mostrarMensaje(Alert.AlertType.INFORMATION, "Instrumento registrado correctamente");

                Stage ventana = (Stage) root.getScene().getWindow();
                ventana.close();
            }

            else {
                mostrarMensaje(Alert.AlertType.ERROR, "No se pudo registrar el instrumento, por favor, revise la conexion con la base de datos");
            }
        }
        catch (IllegalArgumentException e) {
            
            
            mostrarMensaje(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    private Instrumento crearInstrumento(){
        
        String codigo = leerTexto(txtCodigo, "Codigo");
        String marca = leerTexto(txtMarca, "Marca");
        String modelo = leerTexto(txtModelo, "Modelo");
        int anio = leerEntero(txtAnioFabricacion, "Año de fabricacion");
        int costo = leerEntero(txtCosto, "Costo base");

        Musico musico = cmbMusico.getValue();

        if (musico == null) {
            
            throw new IllegalArgumentException("Debe seleccionar un musico");
        }

        String tipo = cmbTipo.getValue();

        if (tipo == null) {
            
            throw new IllegalArgumentException("Debe seleccionar un tipo de instrumento");
        }

        switch (tipo) {
            case "Guitarra":
                
                return new Guitarra(codigo, marca, modelo, anio, costo, Estado.RECIBIDO, musico, leerEntero(txtCuerdas, "Cantidad de cuerdas"), leerOpcion(txtTipoGuitarra, "Tipo de guitarra", "Acústica", "Eléctrica", "Clásica"));

            case "Teclado":

                return new Teclado(codigo, marca, modelo, anio, costo, Estado.RECIBIDO, musico, leerEntero(txtTeclas, "Cantidad de teclas"), leerOpcion(txtAccion, "Tipo de accion", "Sin peso", "Semipesada", "Pesada"));

            case "Percusion":

                return new Percusion(codigo, marca, modelo, anio, costo, Estado.RECIBIDO, musico, leerEntero(txtPiezas, "Cantidad de piezas"), leerOpcion(txtParche, "Tipo de parche", "Sintético", "Natural"));
        
            default:
                throw new IllegalArgumentException("Tipó de instrumento no reconocido");
        }
    }

    private String leerTexto(TextField campo, String nombre){

        String valor = campo.getText().trim();

        if (valor.isEmpty()) {
            
            throw new IllegalArgumentException("El campo " + nombre + " es obligatorio");
        }
        return valor;
    }

    private int leerEntero(TextField campo, String nombre){

        String valor = leerTexto(campo, nombre);

        try {
            return Integer.parseInt(valor);
        }
        catch (NumberFormatException e) {
            
            throw new IllegalArgumentException("EL campo " + nombre + " debe ser un numero entero, sin puntos o comas");
        }
    }

    private String leerOpcion(TextField campo, String nombre, String... opciones){

        String valor = leerTexto(campo, nombre);

       String valorNormalizado = Normalizer.normalize(valor, Normalizer.Form.NFD).replaceAll("\\p{M}", "").toLowerCase();

       for (String opcion : opciones) {

        String opcionNormalizada = Normalizer.normalize(opcion, Normalizer.Form.NFD).replaceAll("\\p{M}", "").toLowerCase();

        if (opcionNormalizada.equals(valorNormalizado)) {

            return opcion;
        }
       }

       throw new IllegalArgumentException (

        "El campo " + nombre + " Solo admite: " + String.join(", ", opciones)
       );
    }

    private void mostrarMensaje(Alert.AlertType tipo, String mensaje){

        Alert alerta = new Alert(tipo);
        
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    private void limpiarCampos(){

        txtCodigo.clear();
        txtMarca.clear();
        txtModelo.clear();
        txtAnioFabricacion.clear();
        txtCosto.clear();

        cmbMusico.setValue(null);
        cmbTipo.setValue(null);

        txtCuerdas = null;
        txtTipoGuitarra = null;

        txtTeclas = null;
        txtAccion = null;

        txtPiezas = null;
        txtParche = null;
    }

    public VBox getRoot () {

        return root;
    }
    
}
