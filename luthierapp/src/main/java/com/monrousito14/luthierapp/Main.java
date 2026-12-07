package com.monrousito14.luthierapp;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import com.monrousito14.luthierapp.view.View;

public class Main extends Application {

    @Override 
    public void start(javafx.stage.Stage primaryStage) throws Exception {

        View view = new View();
        Scene scene = new Scene (view.getRoot());
        primaryStage.setScene(scene);
        primaryStage.setTitle("Luthier App");
        primaryStage.show();


    }

    public static void main(String[] args) {
        launch(args);
    }
}