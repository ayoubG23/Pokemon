package com.example.pokemonproject;

import com.example.pokemonproject.graphics.SelectionView;
import javafx.application.Application;
import javafx.stage.Stage;

public class StartGame extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        stage.setTitle("Pokémon Battle Game");
        stage.setScene(SelectionView.createSelectionScene(stage));
        stage.show();
    }
}
