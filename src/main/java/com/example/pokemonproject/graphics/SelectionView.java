package com.example.pokemonproject.graphics;

import com.example.pokemonproject.model.pokemon.Dex;
import com.example.pokemonproject.model.pokemon.Pokemon;
import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SelectionView {

    public static Scene createSelectionScene(Stage stage) {
        VBox root = new VBox(15);
        root.setStyle("-fx-padding: 30; -fx-alignment: center;");

        Label title = new Label("Choose your Pokémon");
        title.setStyle("-fx-font-size: 20px;");

        ComboBox<Dex> player1Choice = new ComboBox<>(FXCollections.observableArrayList(Dex.values()));
        player1Choice.setPromptText("Player 1 Pokémon");

        ComboBox<Dex> player2Choice = new ComboBox<>(FXCollections.observableArrayList(Dex.values()));
        player2Choice.setPromptText("Player 2 Pokémon");

        Button startBattle = new Button("Start Battle");
        startBattle.setDisable(true);

        // Enable button when both choices are made
        player1Choice.setOnAction(e -> startBattle.setDisable(player1Choice.getValue() == null || player2Choice.getValue() == null));
        player2Choice.setOnAction(e -> startBattle.setDisable(player1Choice.getValue() == null || player2Choice.getValue() == null));

        startBattle.setOnAction(e -> {
            Pokemon p1 = Dex.newPokemon(player1Choice.getValue());
            Pokemon p2 = Dex.newPokemon(player2Choice.getValue());
            BattleView battleView = new BattleView(p1, p2);
            stage.setScene(new Scene(battleView.createContent(), 900, 800));
        });

        root.getChildren().addAll(title, player1Choice, player2Choice, startBattle);
        return new Scene(root, 400, 300);
    }
}
