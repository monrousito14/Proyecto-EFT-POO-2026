package com.monrousito14.luthierapp;

import javafx.application.Application;
import javafx.scene.Scene;

import com.monrousito14.luthierapp.controller.InstrumentoController;
import com.monrousito14.luthierapp.dao.InstrumentoDAOOracle;
import com.monrousito14.luthierapp.repository.InstrumentoRepository;
import com.monrousito14.luthierapp.view.View;

public class Main extends Application {

    @Override 
    public void start(javafx.stage.Stage primaryStage) throws Exception {

       InstrumentoDAOOracle dao = new InstrumentoDAOOracle();

       InstrumentoRepository repository = new InstrumentoRepository(dao);

       InstrumentoController controller = new InstrumentoController(repository);

       View view = new View(controller);

       Scene scene = new Scene(view.getRoot());

       primaryStage.setScene(scene);
       primaryStage.setTitle("Luthier App");
       primaryStage.show();


    }

    public static void main(String[] args) {
        launch(args);
    }
}