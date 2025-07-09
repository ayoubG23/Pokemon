package com.example.pokemonproject.graphics;

import com.example.pokemonproject.model.pokemon.Dex;
import com.example.pokemonproject.model.pokemon.Pokemon;
import com.example.pokemonproject.model.pokemon.Team;
import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.net.URL;

public class SelectionView {
    private static Stage primaryStage;
    GridPane grid = new GridPane();

    public static void setPrimaryStage(Stage stage) {
        primaryStage = stage;
    }

    private ImageView getBackgroundView() {
        URL url = getClass().getResource("/images/Intro.jpg");
        if (url == null) return new ImageView();
        ImageView imageView = new ImageView(new Image(url.toExternalForm()));
        imageView.setFitWidth(800);
        imageView.setFitHeight(1000);
        imageView.setPreserveRatio(true);
        return imageView;
    }

    public void show(Stage stage) {
        GridPane grid = new GridPane();
        grid.setHgap(20);
        grid.setVgap(10);

        // Player 1
        Text p1Text = new Text("Player 1 Pokémon:");
        ComboBox<Dex> p1Combo1 = new ComboBox<>(FXCollections.observableArrayList(Dex.values()));
        ComboBox<Dex> p1Combo2 = new ComboBox<>(FXCollections.observableArrayList(Dex.values()));
        ComboBox<Dex> p1Combo3 = new ComboBox<>(FXCollections.observableArrayList(Dex.values()));
        ComboBox<Dex> p1Combo4 = new ComboBox<>(FXCollections.observableArrayList(Dex.values()));

        // Player 2 (AI or second player)
        Text p2Text = new Text("Player 2 Pokémon:");
        ComboBox<Dex> p2Combo1 = new ComboBox<>(FXCollections.observableArrayList(Dex.values()));
        ComboBox<Dex> p2Combo2 = new ComboBox<>(FXCollections.observableArrayList(Dex.values()));
        ComboBox<Dex> p2Combo3 = new ComboBox<>(FXCollections.observableArrayList(Dex.values()));
        ComboBox<Dex> p2Combo4 = new ComboBox<>(FXCollections.observableArrayList(Dex.values()));

        Button startBtn = new Button("Start Battle");

        // Positioning
        grid.add(p1Text, 0, 0);
        grid.add(p1Combo1, 0, 1);
        grid.add(p1Combo2, 0, 2);
        grid.add(p1Combo3, 0, 3);
        grid.add(p1Combo4, 0, 4);

        grid.add(p2Text, 1, 0);
        grid.add(p2Combo1, 1, 1);
        grid.add(p2Combo2, 1, 2);
        grid.add(p2Combo3, 1, 3);
        grid.add(p2Combo4, 1, 4);

        grid.add(startBtn, 0, 5);

        // On start click
        startBtn.setOnAction(e -> {
            // Erste Prüfung: Sind alle Felder ausgewählt?
            if (
                    p1Combo1.getValue() == null || p1Combo2.getValue() == null || p1Combo3.getValue() == null || p1Combo4.getValue() == null ||
                            p2Combo1.getValue() == null || p2Combo2.getValue() == null || p2Combo3.getValue() == null || p2Combo4.getValue() == null
            ) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Unvollständige Auswahl");
                alert.setHeaderText(null);
                alert.setContentText("Bitte wähle für beide Spieler je 4 verschiedene Pokémon aus.");
                alert.showAndWait();
                return;
            }

            // Zweite Prüfung: Gibt es doppelte Werte?
            if (
                // Spieler 1
                    p1Combo1.getValue().equals(p1Combo2.getValue()) ||
                            p1Combo1.getValue().equals(p1Combo3.getValue()) ||
                            p1Combo1.getValue().equals(p1Combo4.getValue()) ||
                            p1Combo2.getValue().equals(p1Combo3.getValue()) ||
                            p1Combo2.getValue().equals(p1Combo4.getValue()) ||
                            p1Combo3.getValue().equals(p1Combo4.getValue()) ||

                            // Spieler 2
                            p2Combo1.getValue().equals(p2Combo2.getValue()) ||
                            p2Combo1.getValue().equals(p2Combo3.getValue()) ||
                            p2Combo1.getValue().equals(p2Combo4.getValue()) ||
                            p2Combo2.getValue().equals(p2Combo3.getValue()) ||
                            p2Combo2.getValue().equals(p2Combo4.getValue()) ||
                            p2Combo3.getValue().equals(p2Combo4.getValue())
            ) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Duplikate erkannt");
                alert.setHeaderText(null);
                alert.setContentText("Alle ausgewählten Pokémon müssen unterschiedlich sein.");
                alert.showAndWait();
                return;
            }

            // Wenn alles OK ist, geht es weiter
            Team team1 = new Team(new Pokemon[]{
                    Dex.newPokemon(p1Combo1.getValue()), Dex.newPokemon(p1Combo2.getValue()),
                    Dex.newPokemon(p1Combo3.getValue()), Dex.newPokemon(p1Combo4.getValue())
            });

            Team team2 = new Team(new Pokemon[]{
                    Dex.newPokemon(p2Combo1.getValue()), Dex.newPokemon(p2Combo2.getValue()),
                    Dex.newPokemon(p2Combo3.getValue()), Dex.newPokemon(p2Combo4.getValue())
            });

            BattleView battleView = new BattleView(team1, team2);
            Scene battleScene = new Scene(battleView.createContent(), 900, 800);
            stage.setScene(battleScene);
        });
        ImageView background = getBackgroundView();
        background.setPreserveRatio(false); // Stretch image to fill
        StackPane root = new StackPane();
        root.getChildren().addAll(background, grid); // Background first

        Scene scene = new Scene(root, 800, 600);
        // Bind image size to scene
        background.fitWidthProperty().bind(scene.widthProperty());
        background.fitHeightProperty().bind(scene.heightProperty());
        stage.setScene(scene);
        stage.setTitle("Pokémon Selection");
        stage.show();
    }
}
