package com.example.pokemonproject.view;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

/**
 * Screen for setting up or joining a multiplayer server.
 * Includes fields for port input and a list of available servers.
 */
public class ServerLobby {

    public void start(Stage stage) {
        // UI Components
        TextField tfPort = new TextField("12345"); // Default port
        Button btnStartServer = new Button("Start Server");
        ListView<String> lvServers = new ListView<>(); // Placeholder for server list

        // Event Handlers
        btnStartServer.setOnAction(e -> {
            // TODO: Add server initialization logic here
            // For now, directly open the battle view (testing)
            new BattleView().start(new Stage());
            stage.close();
        });

        // Layout Setup
        GridPane root = new GridPane();
        root.add(new Label("Available Servers:"), 0, 0);
        root.add(lvServers, 0, 1);
        root.add(new Label("Port:"), 1, 0);
        root.add(tfPort, 1, 1);
        root.add(btnStartServer, 1, 2);
        root.setHgap(10);
        root.setVgap(10);

        // Scene and Stage Configuration
        stage.setScene(new Scene(root, 400, 300));
        stage.setTitle("Server Lobby");
        stage.show();
    }
}