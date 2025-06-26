package com.example.pokemonproject.graphics;

import com.example.pokemonproject.model.attacke.Attacke;
import com.example.pokemonproject.model.attacke.AttackeReturn;
import com.example.pokemonproject.model.attacke.daneben;
import com.example.pokemonproject.model.pokemon.Pokemon;
import com.example.pokemonproject.model.pokemon.Test;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BattleView {

    private final Pokemon p1;
    private final Pokemon p2;

    private final TextArea log = new TextArea();
    private final Label p1HPLabel = new Label("HP1");
    private final Label p2HPLabel = new Label("HP2");
    private final ProgressBar p1HPBar = new ProgressBar();
    private final ProgressBar p2HPBar = new ProgressBar();
    private final VBox attackButtons = new VBox(5);

    public BattleView(Pokemon p1, Pokemon p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    public VBox createContent() {
        VBox root = new VBox(10);
        root.setPadding(new Insets(15));

        // HP section
        VBox p1Box = new VBox(new Label(p1.getName()), p1HPLabel, p1HPBar);
        VBox p2Box = new VBox(new Label(p2.getName()), p2HPLabel, p2HPBar);
        HBox hpInfo = new HBox(20, p1Box, p2Box);
        updateHpDisplay();

        // Pokémon sprites
        ImageView p1Sprite = getPokemonImage(p1);
        ImageView p2Sprite = getPokemonImage(p2);
        HBox sprites = new HBox(50, p1Sprite, p2Sprite);
        sprites.setPadding(new Insets(10));

        // Attack Buttons (for p1)
        for (int i = 0; i < 4; i++) {
            Attacke attack = p1.getAttack(i);
            Button btn = new Button(attack.getName());
            btn.setOnAction(_ -> useAttack(attack));
            attackButtons.getChildren().add(btn);
        }

        // Battle Log
        log.setEditable(false);
        log.setPrefHeight(300);

        // Background
        ImageView background = getBackgroundImage();

        root.getChildren().addAll(
                hpInfo,
                sprites,
                new Label("Choose Attack for " + p1.getName() + ":"),
                attackButtons,
                new Label("Battle Log:"),
                log,
                background
        );

        return root;
    }

    private void useAttack(Attacke attack) {
        if (p1.getTod() || p2.getTod()) return;

        if (!attack.use()) {
            log.appendText(p1.getName() + " has no AP for this attack.\n");
            return;
        }

        log.appendText(">> Player Turn:\n");
        performAttack(p1, p2, attack);

        if (p2.getTod()) {
            log.appendText(p2.getName() + " fainted! You win.\n");
            disableAttackButtons();
            return;
        }

        log.appendText(">> AI Turn:\n");
        performAIAttack();
    }

    private void performAttack(Pokemon attacker, Pokemon defender, Attacke attack) {
        AttackeReturn result = attack.attacke(attacker, defender);
        Test.useAttacke(result, attacker, defender);
        log.appendText(attacker.getName() + " used " + attack.getName() + "!\n");

        if (result.getDaneben() != daneben.Getroffen) {
            log.appendText("Attack result: " + result.getDaneben() + "\n");
        }

        updateHpDisplay();
    }

    private void performAIAttack() {
        List<Attacke> usable = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            Attacke atk = p2.getAttack(i);
            if (atk.use()) usable.add(atk);
        }

        if (usable.isEmpty()) {
            log.appendText(p2.getName() + " has no attacks left!\n");
            return;
        }

        Attacke aiAttack = usable.get(new Random().nextInt(usable.size()));
        performAttack(p2, p1, aiAttack);

        if (p1.getTod()) {
            log.appendText(p1.getName() + " fainted! Game Over.\n");
            disableAttackButtons();
        }
    }

    private void updateHpDisplay() {
        p1HPLabel.setText("HP: " + p1.getLeben() + "/" + p1.getKP());
        p2HPLabel.setText("HP: " + p2.getLeben() + "/" + p2.getKP());

        p1HPBar.setProgress(p1.getLeben() / (double) p1.getKP());
        p2HPBar.setProgress(p2.getLeben() / (double) p2.getKP());
    }

    private void disableAttackButtons() {
        attackButtons.setDisable(true);
    }

    private ImageView getPokemonImage(Pokemon pokemon) {
        String imageName = pokemon.getName().toLowerCase() + ".png";
        URL url = getClass().getResource("/images/" + imageName);
        if (url == null) {
            System.err.println("Image not found for: " + pokemon.getName());
            return new ImageView();
        }
        ImageView imageView = new ImageView(new Image(url.toExternalForm()));
        imageView.setFitWidth(150);
        imageView.setPreserveRatio(true);
        return imageView;
    }

    private ImageView getBackgroundImage() {
        URL url = getClass().getResource("/images/background.png");
        if (url == null) throw new IllegalStateException("Background image not found.");
        ImageView imageView = new ImageView(new Image(url.toExternalForm()));
        imageView.setFitWidth(800);
        imageView.setFitHeight(600);
        imageView.setPreserveRatio(true);
        return imageView;
    }
}
