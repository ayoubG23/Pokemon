package com.example.pokemonproject.view;

import com.example.pokemonproject.model.pokemon.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

/**
 * The main battle interface displaying Pokémon, HP bars, attack options, and a log.
 */
public class BattleView {

    // Sample Pokémon (replace with actual game logic later)
    private Pokemon playerPokemon = new Glurak();
    private Pokemon enemyPokemon = new Turtok();

    public void start(Stage stage) {
        // HP Bars
        ProgressBar pbPlayerHP = new ProgressBar(1.0);
        ProgressBar pbEnemyHP = new ProgressBar(1.0);

        // Pokémon Sprites (placeholder images)
        ImageView ivPlayer = new ImageView(new Image("file:placeholder.png"));
        ImageView ivEnemy = new ImageView(new Image("file:placeholder.png"));

        // Attack Buttons (dynamically generated from Pokémon's moves)
        VBox attackButtons = new VBox(5);
        for (int i = 0; i < 4; i++) {
            Button btn = new Button(playerPokemon.getAt()[i].getName());
            int finalI = i;
            btn.setOnAction(e -> {
                // TODO: Connect to battle logic (e.g., send attack choice to server)
                updateHPBars(pbPlayerHP, pbEnemyHP); // Update UI after attack
            });
            attackButtons.getChildren().add(btn);
        }

        // Battle Log (to display attack results)
        TextArea taLog = new TextArea();
        taLog.setEditable(false);

        // Layout Assembly
        HBox pokemonDisplay = new HBox(50, ivPlayer, ivEnemy);
        BorderPane root = new BorderPane();
        root.setTop(new HBox(10, pbPlayerHP, pbEnemyHP));
        root.setCenter(pokemonDisplay);
        root.setBottom(new VBox(10, attackButtons, taLog));
        root.setPadding(new Insets(10));

        // Scene and Stage Configuration
        stage.setScene(new Scene(root, 600, 400));
        stage.setTitle("Battle!");
        stage.show();
    }

    // Updates HP bars based on current Pokémon health
    private void updateHPBars(ProgressBar pbPlayer, ProgressBar pbEnemy) {
        pbPlayer.setProgress((double) playerPokemon.getLeben() / playerPokemon.getKP());
        pbEnemy.setProgress((double) enemyPokemon.getLeben() / enemyPokemon.getKP());
    }
}