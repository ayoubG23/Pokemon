package com.example.pokemonproject;

import com.example.pokemonproject.graphics.SelectionView;
import javafx.application.Application;
import javafx.stage.Stage;

public class StartGame extends Application {
    private static Stage mainStage;

    public static void main(String[] args) {
        launch(args);
    }

    public static void restartGame() {
        new SelectionView().show(mainStage);
    }

    @Override
    public void start(Stage primaryStage) {
        mainStage = primaryStage;
        SelectionView.setPrimaryStage(primaryStage);  //
        new SelectionView().show(primaryStage);
    }
}
