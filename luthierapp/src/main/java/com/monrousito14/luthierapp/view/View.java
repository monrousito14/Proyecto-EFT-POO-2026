package com.monrousito14.luthierapp.view;

import com.monrousito14.luthierapp.model.Estado;
import com.monrousito14.luthierapp.model.Instrumento;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

import com.monrousito14.luthierapp.controller.InstrumentoController;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.Modality;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

public class View {

    private BorderPane root;
    private TableView <Instrumento> tablaInstrumentos = new TableView<>();
    private ObservableList<Instrumento> datos = FXCollections.observableArrayList();
    private TextField buscador = new TextField();
    private Label lblCantidad = new Label();
    private Label lblCostoTotal = new Label();
    private Label lblMensaje = new Label();
    private Button btnNuevo = new Button ("Nuevo");
    private Button btnEditar = new Button ("Editar");
    private Button btnEliminar = new Button ("Eliminar");
    private Button btnResumen = new Button("Resumen");
    private InstrumentoController controller;

    
    public View(InstrumentoController controller) {

        this.controller = controller;
        this.root = new BorderPane();

        lblMensaje.setMaxWidth(Double.MAX_VALUE);
        lblMensaje.setAlignment(Pos.CENTER);
        lblMensaje.setVisible(false);
        lblMensaje.setManaged(false);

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
        tituloSeccion.setStyle(

            "-fx-font-size: 20px;" + 
            "-fx-font-weight: bold;" + 
            "-fx-text-fill: #1E385B;"
        );

        buscador.setPromptText("Buscar por codigo, marca, modelo o musico...");
        buscador.setStyle(
            "-fx-background-color: #ffffff;" +
            "-fx-pref-height: 35px;"
        );

        buscador.textProperty().addListener((observable, oldValue, newText) -> aplicarFiltro(newText));

        TableColumn <Instrumento, String> colCodigo = new TableColumn <>("Codigo");
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        
        TableColumn <Instrumento, String> colTipo = new TableColumn <>("Tipo");
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));

        TableColumn <Instrumento, String> colMarca = new TableColumn <>("Marca");
        colMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));

        TableColumn <Instrumento, String> colModelo = new TableColumn <>("Modelo");
        colModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));

        TableColumn <Instrumento, String> colMusico = new TableColumn <>("Musico");
        colMusico.setCellValueFactory(cell -> new javafx.beans.property.ReadOnlyStringWrapper(cell.getValue().getMusico().toString())
);
        TableColumn <Instrumento, String> colEstado = new TableColumn <>("Estado");
        colEstado.setCellValueFactory(cell ->
    new javafx.beans.property.ReadOnlyStringWrapper(
        cell.getValue().getEstado().toString()
    )
);

        TableColumn<Instrumento, Number> colCosto = new TableColumn<>("Costo");
colCosto.setCellValueFactory(cell ->
    new javafx.beans.property.ReadOnlyObjectWrapper<>(cell.getValue().calcularCostoCalibracion())
);

        tablaInstrumentos.getColumns().add(colCodigo);
        tablaInstrumentos.getColumns().add(colTipo);
        tablaInstrumentos.getColumns().add(colMarca);
        tablaInstrumentos.getColumns().add(colModelo);
        tablaInstrumentos.getColumns().add(colMusico);
        tablaInstrumentos.getColumns().add(colEstado);
        tablaInstrumentos.getColumns().add(colCosto);

        tablaInstrumentos.setItems(datos);
        tablaInstrumentos.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tablaInstrumentos.setPrefHeight(300);

        tablaInstrumentos.setRowFactory(tv -> new TableRow<Instrumento>() {
            @Override
            protected void updateItem(Instrumento item, boolean empty) {
                super.updateItem(item, empty);
                if (item == null || empty) {
                    setStyle("");
                } else if (item.getEstado() == Estado.ENTREGADO) {
                    setStyle(

                    "-fx-background-color: #D3D3D3;"
                    );

                } else {
                    setStyle("");
                }
            }
        });
               
        VBox contenido = new VBox(15);
        contenido.getChildren().addAll(lblMensaje ,tituloSeccion, buscador, tablaInstrumentos);
        contenido.setStyle(

            "-fx-background-color: #F1F2F5;" +
            "-fx-padding: 25px;"
        );

        VBox.setVgrow(tablaInstrumentos, Priority.ALWAYS);
        tablaInstrumentos.setMaxHeight(Double.MAX_VALUE);
        contenido.setPadding(new Insets(25));
        root.setCenter(contenido);


        lblCantidad.setText("Instrumentos registrados: 0");
        lblCantidad.setStyle(

            "-fx-text-fill: #1E385B;" +
            "-fx-font-size: 14px;" +
            "-fx-font-weight: bold;"
        );


        lblCostoTotal.setText("Costo Total: 0");
        lblCostoTotal.setStyle(

            "-fx-text-fill: #1E385B;" +
            "-fx-font-size: 14px;" +
            "-fx-font-weight: bold;"
        );
 
        VBox indicadores = new VBox (8);
        indicadores.getChildren().addAll(lblCantidad, lblCostoTotal);

        indicadores.setStyle(

            "-fx-background-color: white;" +
            "-fx-padding: 15px;" 
        );


        HBox botones = new HBox (10);
        botones.getChildren().addAll(btnNuevo, btnEditar, btnEliminar, btnResumen);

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

        btnResumen.setStyle(

            "-fx-background-color: #4A90E2;" +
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

        btnNuevo.setOnAction(e -> {

            FormularioInstrumento formulario = new FormularioInstrumento(controller);

            Stage ventana = new Stage();
            ventana.initOwner(root.getScene().getWindow());
            ventana.setTitle("Registrar instrumento");
            ventana.initModality(Modality.APPLICATION_MODAL);
            ventana.setScene(new Scene (formulario.getRoot()));

            ventana.showAndWait();

            cargarInstrumentos();

            if (formulario.isGuardado()) {

                mostrarMensaje("Instrumento registrado correctamente");
            }
        });

        btnEditar.setOnAction(e -> {

            Instrumento seleccionado = tablaInstrumentos.getSelectionModel().getSelectedItem();

            if (seleccionado == null) {

                Alert alerta = new Alert(Alert.AlertType.WARNING);
                alerta.setHeaderText(null);
                alerta.setContentText("Debe seleccionar un instrumento para editar");
                alerta.showAndWait();
                return;

            }

            FormularioInstrumento formulario = new FormularioInstrumento(controller, seleccionado);

            Stage ventana = new Stage();
            ventana.initOwner(root.getScene().getWindow());
            ventana.setTitle("Editar instrumento");
            ventana.initModality(Modality.APPLICATION_MODAL);
            ventana.setScene(new Scene(formulario.getRoot()));

            ventana.showAndWait();

            cargarInstrumentos();

            if (formulario.isGuardado()) {

                mostrarMensaje("Instrumento actualizado correctamente");
            }

        });

        btnEliminar.setOnAction(e -> {

            Instrumento seleccionado = tablaInstrumentos.getSelectionModel().getSelectedItem();

            if (seleccionado == null) {

                Alert alerta = new Alert(Alert.AlertType.WARNING);
                alerta.setHeaderText(null);
                alerta.setContentText("Debe seleccionar un instrumento para eliminar");
                alerta.showAndWait();
                return;
            }

            Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
            confirmacion.setHeaderText(null);
            confirmacion.setContentText(
                "¿Esta seguro de eliminar el instrumento " + seleccionado.getCodigo() + "?"
            );

            ButtonType resultado = confirmacion.showAndWait().orElse(ButtonType.CANCEL);

            if (resultado != ButtonType.OK) {

                return;
            }

            boolean eliminado = controller.eliminarInstrumento(seleccionado.getCodigo());

            if (eliminado) {

                Alert alerta = new Alert(Alert.AlertType.INFORMATION);
                alerta.setHeaderText(null);
                alerta.setContentText("Instrumento eliminado correctamente");
                alerta.showAndWait();

                cargarInstrumentos();

            } else {

                Alert alerta = new Alert(Alert.AlertType.ERROR);
                alerta.setHeaderText(null);
                alerta.setContentText("No se pudo eliminar el instrumento");
                alerta.showAndWait();
            }
        });

        btnResumen.setOnAction(e -> {

            Instrumento seleccionado = tablaInstrumentos.getSelectionModel().getSelectedItem();

            if (seleccionado == null) {

                Alert alerta = new Alert(Alert.AlertType.WARNING);
                alerta.setHeaderText(null);
                alerta.setContentText("Debe seleccionar un instrumento para generar su resumen");
                alerta.showAndWait();
                return;
            }

            String resumen = seleccionado.generarResumenOrden();

            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Resumen de orden y servicio");
            alerta.setHeaderText("Orden de servicio - " + seleccionado.getCodigo());
            alerta.setContentText(resumen);
            alerta.showAndWait();

        });

        cargarInstrumentos();
    }

    private void cargarInstrumentos () {
        datos.setAll(controller.listarInstrumentos());
        actualizarIndicadores();
    }

    private void aplicarFiltro(String texto){
        if(texto == null || texto.trim().isEmpty()){
            tablaInstrumentos.setItems(datos);
            return;
        }

        String filtro = texto.toLowerCase();
        ObservableList<Instrumento> filtrados = FXCollections.observableArrayList();
        for (Instrumento ins : datos) {
            if (ins.getCodigo().toLowerCase().contains(filtro)
            || ins.getTipo().toLowerCase().contains(filtro)
            || ins.getMarca().toLowerCase().contains(filtro)
            || ins.getModelo().toLowerCase().contains(filtro)
            || ins.getMusico().toString().toLowerCase().contains(filtro)
            || ins.getEstado().toString().toLowerCase().contains(filtro)) {
                filtrados.add(ins);
            }

        }

        tablaInstrumentos.setItems(filtrados);


    }

    public BorderPane getRoot(){
        return root;
    }

    public TableView<Instrumento> getTablaInstrumentos(){
        return tablaInstrumentos;
    }

    public ObservableList<Instrumento> getDatos(){
        return datos;
    }
    
    public TextField getBuscador(){
        return buscador;
    }

    public Label getLblCantidad(){
        return lblCantidad;
    }

    public Label getLblCostoTotal(){
        return lblCostoTotal;
    }

    public Button getBtnNuevo(){
        return btnNuevo;
    }

    public Button getBtnEditar(){
        return btnEditar;
    }

    public Button getBtnEliminar(){
        return btnEliminar;
    }

    public Button getBtnResumen(){
        return btnResumen;
    }

    public void actualizarIndicadores(){
        lblCantidad.setText("Instrumentos registrados: " + datos.size());
        double suma = 0;
        for (Instrumento ins : datos){
            suma += ins.calcularCostoCalibracion();
        }

        lblCostoTotal.setText("Costo total: $" + suma);
    }

    public void mostrarMensaje(String mensaje) {

        lblMensaje.setText(mensaje);

        lblMensaje.setStyle(

            "-fx-background-color: #E2F5E9;" +
            "-fx-text-fill: #216E39;" +
            "-fx-padding: 10px;" +
            "-fx-background-radius: 6px;" +
            "-fx-font-weight: bold;"
        );

        lblMensaje.setVisible(true);
        lblMensaje.setManaged(true);
    }
    
}
