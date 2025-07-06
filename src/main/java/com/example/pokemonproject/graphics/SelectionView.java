package com.example.pokemonproject.graphics;

import com.example.pokemonproject.model.pokemon.Dex;
import com.example.pokemonproject.model.pokemon.Pokemon;
import com.example.pokemonproject.model.pokemon.Team;
import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.util.List;

public class SelectionView {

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
            if ( //HIER MUSS NOCH CHECK HIN, DASS ALLE UNTERSCHIEDLICH SIND
                    p1Combo1.getValue() == null || p1Combo2.getValue() == null || p1Combo3.getValue() == null || p1Combo4.getValue() == null||
                    p2Combo1.getValue() == null || p2Combo2.getValue() == null || p2Combo3.getValue() == null || p2Combo4.getValue() == null)  {
                return; // could show error message
            }

            Team team1 = new Team(new Pokemon[]{Dex.newPokemon(p1Combo1.getValue()),Dex.newPokemon(p1Combo2.getValue()),Dex.newPokemon(p1Combo3.getValue()),Dex.newPokemon(p1Combo4.getValue())});
            /*team1.addPokemon(p1Combo1.getValue());
            team1.addPokemon(p1Combo2.getValue());
            team1.addPokemon(p1Combo3.getValue());
            team1.addPokemon(p1Combo4.getValue());
            team1.setAktuell(p1Combo1.getValue());*/
            Team team2 = new Team(new Pokemon[]{Dex.newPokemon(p2Combo1.getValue()),Dex.newPokemon(p2Combo2.getValue()),Dex.newPokemon(p2Combo3.getValue()),Dex.newPokemon(p2Combo4.getValue())});
            /*team1.addPokemon(p2Combo1.getValue());
            team1.addPokemon(p2Combo2.getValue());
            team1.addPokemon(p2Combo3.getValue());
            team1.addPokemon(p2Combo4.getValue());
            team2.setAktuell(p2Combo1.getValue());*/

            // Start battle
            BattleView battleView = new BattleView(team1, team2);
            Scene battleScene = new Scene(battleView.createContent(), 900, 800);
            stage.setScene(battleScene);
        });

        Scene scene = new Scene(grid, 600, 300);
        stage.setScene(scene);
        stage.setTitle("Pokémon Selection");
        stage.show();
    }
}
