package com.example.pokemonproject;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class StartGame extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws IOException {
        BattleView battleView = new BattleView();
        Scene scene = new Scene(battleView.createContent(), 800, 600);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Pokemon Battle");
        primaryStage.show();
    }
}