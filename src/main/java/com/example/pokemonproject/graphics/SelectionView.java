package com.example.pokemonproject.graphics;

import com.example.pokemonproject.model.pokemon.Dex;
import com.example.pokemonproject.model.pokemon.Pokemon;
import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.net.URL;
import java.util.List;

public class SelectionView {

    public void show(Stage stage) {
        // UI layout
        GridPane grid = new GridPane();
        grid.setHgap(20);
        grid.setVgap(10);

        // Player 1
        Text p1Text = new Text("Player 1 Pokémon:");
        ComboBox<Dex> p1Combo1 = new ComboBox<>(FXCollections.observableArrayList(Dex.values()));
        ComboBox<Dex> p1Combo2 = new ComboBox<>(FXCollections.observableArrayList(Dex.values()));

        // Player 2
        Text p2Text = new Text("Player 2 Pokémon:");
        ComboBox<Dex> p2Combo1 = new ComboBox<>(FXCollections.observableArrayList(Dex.values()));
        ComboBox<Dex> p2Combo2 = new ComboBox<>(FXCollections.observableArrayList(Dex.values()));

        Button startBtn = new Button("Start Battle");

        // Positioning
        grid.add(p1Text, 0, 0);
        grid.add(p1Combo1, 0, 1);
        grid.add(p1Combo2, 0, 2);

        grid.add(p2Text, 1, 0);
        grid.add(p2Combo1, 1, 1);
        grid.add(p2Combo2, 1, 2);

        grid.add(startBtn, 0, 3);

        // Style for visibility over background
        grid.setStyle("-fx-padding: 40; -fx-font-size: 16; -fx-text-fill: white;");

        // Load and set background image
        ImageView bgView = getIntroBackground();
        bgView.setFitWidth(1200);
        bgView.setFitHeight(600);
        bgView.setPreserveRatio(false);

        // StackPane to layer background and grid
        StackPane root = new StackPane(bgView, grid);

        Scene scene = new Scene(root, 1200, 600);
        stage.setScene(scene);
        stage.setTitle("Pokémon Selection");
        stage.show();

        // Start battle on button click
        startBtn.setOnAction(e -> {
            if (p1Combo1.getValue() == null || p1Combo2.getValue() == null ||
                    p2Combo1.getValue() == null || p2Combo2.getValue() == null) {
                return;
            }

            List<Pokemon> team1 = List.of(
                    Dex.newPokemon(p1Combo1.getValue()),
                    Dex.newPokemon(p1Combo2.getValue())
            );
            List<Pokemon> team2 = List.of(
                    Dex.newPokemon(p2Combo1.getValue()),
                    Dex.newPokemon(p2Combo2.getValue())
            );

            BattleView battleView = new BattleView(team1, team2);
            Scene battleScene = new Scene(battleView.createContent(), 900, 800);
            stage.setScene(battleScene);
        });
    }

    private ImageView getIntroBackground() {
        try {
            URL url = getClass().getResource("/images/Intro.jpg");
            if (url == null) return new ImageView();
            return new ImageView(new Image(url.toExternalForm()));
        } catch (Exception e) {
            System.err.println("Failed to load Intro.jpg: " + e.getMessage());
            return new ImageView();
        }
    }
}
