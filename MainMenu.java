package com.example.pokemonproject.view;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * The main menu of the Pokémon Battle Simulator.
 * Allows users to choose between multiplayer (server) mode or exiting the game.
 */
public class MainMenu extends Application {

    @Override
    public void start(Stage primaryStage) {
        // UI Components
        Button btnMultiplayer = new Button("Multiplayer (Server)");
        Button btnExit = new Button("Exit");

        // Event Handlers
        btnMultiplayer.setOnAction(e -> {
            // Open the server lobby window and close the main menu
            new ServerLobby().start(new Stage());
            primaryStage.close();
        });

        btnExit.setOnAction(e -> primaryStage.close());

        // Layout Setup
        VBox root = new VBox(20, btnMultiplayer, btnExit);
        root.setStyle("-fx-alignment: center; -fx-padding: 20;");

        // Scene and Stage Configuration
        Scene scene = new Scene(root, 300, 200);
        primaryStage.setTitle("Pokémon Battle Simulator");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // Launch the application
    public static void main(String[] args) {
        launch(args);
    }
}