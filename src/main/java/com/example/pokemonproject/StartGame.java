package com.example.pokemonproject;

import com.example.pokemonproject.graphics.BattleView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class StartGame extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        BattleView battleView = new BattleView();
        Scene scene = new Scene(battleView.createContent(), 830, 800);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Pokemon Battle");
        primaryStage.show();
    }
}