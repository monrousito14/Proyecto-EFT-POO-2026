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

import javafx.event.ActionEvent;

public class FormularioInstrumento {

    private VBox root;
    private Label lblMensaje;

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

    private Instrumento instrumentoEditar;

    private boolean guardado = false;

    public FormularioInstrumento(InstrumentoController controller) {

        this.controller = controller;

        root = new VBox(0);
        

        root.setStyle(

            "-fx-background-color: #F1F2F5;"
        );

        Label titulo = new Label("Taller de Luthería Reloncaví");
        Label subtitulo = new Label("Gestion de Instrumentos");

        VBox header = new VBox(5);
        header.getChildren().addAll(titulo, subtitulo);

        header.setStyle(

            "-fx-background-color: #1E385B;" +
            "-fx-padding: 20px;" +
            "-fx-border-color: transparent transparent #E5B33D transparent;"  +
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

        VBox formulario = new VBox(12);

        lblMensaje = new Label();
        lblMensaje.setMaxWidth(Double.MAX_VALUE);
        lblMensaje.setAlignment(javafx.geometry.Pos.CENTER);
        lblMensaje.setTextAlignment(javafx.scene.text.TextAlignment.CENTER);
        lblMensaje.setWrapText(true);
        lblMensaje.setVisible(false);
        lblMensaje.setManaged(false);

        formulario.setPadding(new javafx.geometry.Insets(25));

        Label lblCodigo = new Label("Codigo: ");
        txtCodigo = new TextField();
        txtCodigo.setPromptText("Ej: INS001");
        txtCodigo.setMaxWidth(350);
        estilizarCampos(txtCodigo);

        Label lblMarca = new Label("Marca: ");
        txtMarca = new TextField();
        txtMarca.setPromptText("Ej: Yamaha");
        txtMarca.setMaxWidth(350);
        estilizarCampos(txtMarca);

        Label lblModelo = new Label("Modelo: ");
        txtModelo = new TextField();
        txtModelo.setPromptText("Ej: F310");
        txtModelo.setMaxWidth(350);
        estilizarCampos(txtModelo);

        Label lblAnio = new Label("Año de fabricacion: ");
        txtAnioFabricacion = new TextField();
        txtAnioFabricacion.setPromptText("Ej: 2024");
        txtAnioFabricacion.setMaxWidth(350);
        estilizarCampos(txtAnioFabricacion);

        Label lblCosto = new Label("Costo base: ");
        txtCosto = new TextField();
        txtCosto.setPromptText("Ej: 100000");
        txtCosto.setMaxWidth(350);
        estilizarCampos(txtCosto);

        Label lblTipo = new Label("Tipo de instrumento: ");
        cmbTipo = new ComboBox<>();

        cmbTipo.setMaxWidth(350);
        estilizarCombo(cmbTipo);

        Label lblMusico = new Label("Musico: ");
        cmbMusico = new ComboBox<>();

        cmbMusico.setMaxWidth(350);
        estilizarCombo (cmbMusico);

        VBox camposEspecificos = new VBox(10);

        btnRegistrar = new Button("Registrar instrumento");

        btnRegistrar.setStyle(

            "-fx-background-color: #1E385B;" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 10px 20px;" +
            "-fx-background-radius: 6px;" +
            "-fx-cursor: hand"
        );

        cmbTipo.getItems().addAll("Guitarra", "Teclado", "Percusion");

        formulario.getChildren().addAll(lblMensaje ,lblCodigo, txtCodigo, lblMarca, txtMarca, lblModelo, txtModelo, lblAnio, txtAnioFabricacion, lblCosto, txtCosto, lblMusico, cmbMusico, lblTipo, cmbTipo, camposEspecificos, btnRegistrar);

        root.getChildren().addAll(header, formulario);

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
                txtCuerdas.setMaxWidth(350);
                estilizarCampos(txtCuerdas);

                Label lblTipoGuitarra = new Label("Tipo de guitarra: ");
                txtTipoGuitarra = new TextField();
                txtTipoGuitarra.setPromptText("Ej: Acústica");
                txtTipoGuitarra.setMaxWidth(350);
                estilizarCampos(txtTipoGuitarra);

                camposEspecificos.getChildren().addAll(lblCuerdas, txtCuerdas, lblTipoGuitarra, txtTipoGuitarra);
            } 
            
            else if (tipoSeleccionado.equals("Teclado")) {

                Label lblTeclas = new Label("Cantidad de teclas: ");
                txtTeclas = new TextField();
                txtTeclas.setPromptText("Ej: 61");
                txtTeclas.setMaxWidth(350);
                estilizarCampos(txtTeclas);

                Label lblAccion = new Label("Tipo de accion: ");
                txtAccion = new TextField();
                txtAccion.setPromptText("Ej: Semipesada");
                txtAccion.setMaxWidth(350);
                estilizarCampos(txtAccion);

                camposEspecificos.getChildren().addAll(lblTeclas, txtTeclas, lblAccion, txtAccion);
 
            } 
            
            else if (tipoSeleccionado.equals("Percusion")) {

                Label lblPiezas = new Label("Cantidad de piezas: ");
                txtPiezas = new TextField();
                txtPiezas.setPromptText("Ej: 5");
                txtPiezas.setMaxWidth(350);
                estilizarCampos(txtPiezas);

                Label lblParche = new Label("Tipo de parche: ");
                txtParche = new TextField();
                txtParche.setPromptText("Ej: Sintético");
                txtParche.setMaxWidth(350);
                estilizarCampos(txtParche);

                camposEspecificos.getChildren().addAll(lblPiezas, txtPiezas, lblParche, txtParche);

            }
        });

        btnRegistrar.setOnAction(e -> registrarInstrumento());
        cargarMusicos();

       }

        public FormularioInstrumento(InstrumentoController controller, Instrumento instrumento) {

            this(controller);
            this.instrumentoEditar = instrumento;
            cargarDatosInstrumento();
    }

    private void cargarDatosInstrumento() {

        txtCodigo.setText(instrumentoEditar.getCodigo());
        txtCodigo.setDisable(true);

        txtMarca.setText(instrumentoEditar.getMarca());
        txtModelo.setText(instrumentoEditar.getModelo());
        txtAnioFabricacion.setText(String.valueOf(instrumentoEditar.getAnioFabricacion()));
        txtCosto.setText(String.valueOf(instrumentoEditar.getCostoBase()));

        cmbMusico.setValue(instrumentoEditar.getMusico());

        if (instrumentoEditar instanceof Guitarra) {

            Guitarra guitarra = (Guitarra) instrumentoEditar;

            cmbTipo.setValue("Guitarra");
            cmbTipo.getOnAction().handle(new ActionEvent());

            txtCuerdas.setText(String.valueOf(guitarra.getCuerdas()));
            txtTipoGuitarra.setText(guitarra.getTipoGuitarra());

        } else if (instrumentoEditar instanceof Teclado) {

            Teclado teclado = (Teclado) instrumentoEditar;

            cmbTipo.setValue("Teclado");
            cmbTipo.getOnAction().handle(new ActionEvent());

            txtTeclas.setText(String.valueOf(teclado.getTeclas()));
            txtAccion.setText(teclado.getTipoAccion());

        } else if (instrumentoEditar instanceof Percusion) {

            Percusion percusion = (Percusion) instrumentoEditar;

            cmbTipo.setValue("Percusion");
            cmbTipo.getOnAction().handle(new ActionEvent());

            txtPiezas.setText(String.valueOf(percusion.getPiezas()));
            txtParche.setText(percusion.getTipoParche());
        }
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

            if (instrumentoEditar == null && controller.buscarInstrumento(instrumento.getCodigo()) != null) {
                
                throw new IllegalArgumentException("Ya existe un instrumento con el codigo " + instrumento.getCodigo());
            }

            boolean resultado = instrumentoEditar == null
                ? controller.registrarInstrumento(instrumento)
                : controller.actualizarInstrumento(instrumento);

            if (resultado) {

                guardado = true;
                
                Stage ventana = (Stage) root.getScene().getWindow();
                ventana.close();
            }

            else {
                mostrarMensaje(Alert.AlertType.ERROR, "No se pudo guardar el instrumento. Revise la conexion con la base de datos");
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

        Estado estado = instrumentoEditar == null
            ? Estado.RECIBIDO
            : instrumentoEditar.getEstado();

        switch (tipo) {
            case "Guitarra":
                
                return new Guitarra(codigo, marca, modelo, anio, costo, estado, musico, leerEntero(txtCuerdas, "Cantidad de cuerdas"), leerOpcion(txtTipoGuitarra, "Tipo de guitarra", "Acústica", "Eléctrica", "Clásica"));

            case "Teclado":

                return new Teclado(codigo, marca, modelo, anio, costo, estado, musico, leerEntero(txtTeclas, "Cantidad de teclas"), leerOpcion(txtAccion, "Tipo de accion", "Sin peso", "Semipesada", "Pesada"));

            case "Percusion":

                return new Percusion(codigo, marca, modelo, anio, costo, estado, musico, leerEntero(txtPiezas, "Cantidad de piezas"), leerOpcion(txtParche, "Tipo de parche", "Sintético", "Natural"));
        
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

       lblMensaje.setText(mensaje);

       if (tipo == Alert.AlertType.ERROR) {

            lblMensaje.setStyle(

                "-fx-background-color: #FDECEA;" +
                "-fx-text-fill: #B71C1C;" +
                "-fx-padding: 10px;" +
                "-fx-background-radius: 6px;" +
                "-fx-font-weight: bold;"


            );
       }

       lblMensaje.setVisible(true);
       lblMensaje.setManaged(true);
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

    private void estilizarCampos (TextField campo) {

        campo.setStyle(

            "-fx-background-color: white;" +
            "-fx-border-color: #C9D1DC;" +
            "-fx-border-radius: 6px;" +
            "-fx-background-radius: 6px;" +
            "-fx-padding: 8px;" +
            "-fx-font-size: 13px;"

        );
    }

    private void estilizarCombo (ComboBox<?> campo) {

        campo.setStyle(

            "-fx-background-color: white;" +
            "-fx-border-color: #C9D1DC;" +
            "-fx-border-radius: 6px;" +
            "-fx-background-radius: 6px;" +
            "-fx-font-size: 13px;"
        );

    }

    public VBox getRoot () {

        return root;
    }

    public boolean isGuardado() {

        return guardado;
    }
    
}
