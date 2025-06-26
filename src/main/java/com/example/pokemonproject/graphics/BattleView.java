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
import java.util.List;
import java.util.Random;

public class BattleView {
    private final TextArea log = new TextArea();
    private final Label p1HPLabel = new Label();
    private final Label p2HPLabel = new Label();
    private final Label p1NameLabel = new Label();
    private final Label p2NameLabel = new Label();
    private final ProgressBar p1HPBar = new ProgressBar();
    private final ProgressBar p2HPBar = new ProgressBar();
    private final ImageView p1ImageView = new ImageView();
    private final ImageView p2ImageView = new ImageView();

    private final List<Pokemon> p1Team;
    private final List<Pokemon> p2Team;
    private int p2Active = 0;
    private int p1Active = 0;

    private VBox attackButtons;

    public BattleView(List<Pokemon> p1Team, List<Pokemon> p2Team) {
        this.p1Team = p1Team;
        this.p2Team = p2Team;
    }

    private Pokemon getP1() {
        return p1Team.get(p1Active);
    }

    private Pokemon getP2() {
        return p2Team.get(p2Active);
    }

    public VBox createContent() {
        VBox root = new VBox(10);
        root.setPadding(new Insets(15));

        // HP Info
        VBox p1Box = new VBox(p1NameLabel, p1HPLabel, p1HPBar);
        VBox p2Box = new VBox(p2NameLabel, p2HPLabel, p2HPBar);
        HBox hpInfo = new HBox(40, p1Box, p2Box);

        // Pokémon Images
        p1ImageView.setFitWidth(150);
        p1ImageView.setPreserveRatio(true);
        p2ImageView.setFitWidth(150);
        p2ImageView.setPreserveRatio(true);
        HBox imageRow = new HBox(40, p1ImageView, p2ImageView);

        // Attack buttons
        attackButtons = new VBox(5);
        for (int i = 0; i < 4; i++) {
            int index = i;
            Button btn = new Button();
            btn.setOnAction(_ -> {
                useAttack(getP1().getAttack(index));
                aiTurn();
            });
            attackButtons.getChildren().add(btn);
        }

        // Switch Button
        Button switchButton = new Button("Switch Pokémon");
        switchButton.setOnAction(_ -> {
            switchP1Pokemon();
            aiTurn(); // AI should act after player switch
        });

        // Log
        log.setEditable(false);
        log.setPrefHeight(200);

        // Load initial state
        updatePokemonDisplay();
        updateAttackButtons();

        // Background
        ImageView bgView = getBackgroundView();

        root.getChildren().addAll(hpInfo, imageRow,
                new Label("Choose Attack for " + getP1().getName() + ":"),
                attackButtons, switchButton,
                new Label("Battle Log:"), log, bgView);

        return root;
    }

    private ImageView getBackgroundView() {
        URL url = getClass().getResource("/images/background.png");
        ImageView imageView = new ImageView();
        if (url != null) {
            imageView.setImage(new Image(url.toExternalForm()));
        }
        imageView.setFitWidth(800);
        imageView.setFitHeight(600);
        imageView.setPreserveRatio(true);
        return imageView;
    }

    private void useAttack(Attacke attack) {
        if (!attack.use()) {
            log.appendText(getP1().getName() + " has no AP for this attack.\n");
            return;
        }
        AttackeReturn result = attack.attacke(getP1(), getP2());
        Test.useAttacke(result, getP1(), getP2());
        log.appendText(getP1().getName() + " used " + attack.getName() + "!\n");

        if (result.getDaneben() != daneben.Getroffen) {
            log.appendText("Attack result: " + result.getDaneben() + "\n");
        }

        checkP2Faint();

        updatePokemonDisplay();
    }

    private void aiTurn() {
        if (getP2().getTod()) return;

        Attacke attack = chooseRandomAttack(getP2());
        if (attack == null || !attack.use()) {
            log.appendText(getP2().getName() + " has no usable attack!\n");
            return;
        }

        AttackeReturn result = attack.attacke(getP2(), getP1());
        Test.useAttacke(result, getP2(), getP1());
        log.appendText(getP2().getName() + " used " + attack.getName() + "!\n");

        if (result.getDaneben() != daneben.Getroffen) {
            log.appendText("Attack result: " + result.getDaneben() + "\n");
        }

        checkP1Faint();

        updatePokemonDisplay();
    }

    private Attacke chooseRandomAttack(Pokemon p) {
        List<Attacke> attacks = List.of(p.getAttacks());
        Random rand = new Random();
        for (int i = 0; i < attacks.size(); i++) {
            int index = rand.nextInt(attacks.size());
            Attacke attack = attacks.get(index);
            if (attack.getAP() > 0) return attack;
        }
        return null;
    }

    private void switchP1Pokemon() {
        int next = (p1Active + 1) % p1Team.size();
        if (!p1Team.get(next).getTod()) {
            p1Active = next;
            log.appendText("Player 1 switched to " + getP1().getName() + "\n");
            updatePokemonDisplay();
            updateAttackButtons();
        } else {
            log.appendText(getP1().getName() + " is fainted and can't be switched in!\n");
        }
    }

    private void checkP2Faint() {
        if (getP2().getTod()) {
            log.appendText(getP2().getName() + " fainted!\n");
            for (int i = 0; i < p2Team.size(); i++) {
                if (i != p2Active && !p2Team.get(i).getTod()) {
                    p2Active = i;
                    log.appendText("AI switched to " + getP2().getName() + "\n");
                    break;
                }
            }
        }
    }

    private void checkP1Faint() {
        if (getP1().getTod()) {
            log.appendText(getP1().getName() + " fainted!\n");
            for (int i = 0; i < p1Team.size(); i++) {
                if (i != p1Active && !p1Team.get(i).getTod()) {
                    p1Active = i;
                    log.appendText("Player switched to " + getP1().getName() + "\n");
                    updateAttackButtons();
                    break;
                }
            }
        }
    }

    private void updatePokemonDisplay() {
        p1NameLabel.setText(getP1().getName());
        p2NameLabel.setText(getP2().getName());

        p1HPLabel.setText("HP: " + getP1().getLeben());
        p2HPLabel.setText("HP: " + getP2().getLeben());

        p1HPBar.setProgress(getP1().getLeben() / (double) getP1().getKP());
        p2HPBar.setProgress(getP2().getLeben() / (double) getP2().getKP());

        p1ImageView.setImage(getPokemonImage(getP1()));
        p2ImageView.setImage(getPokemonImage(getP2()));
    }

    private void updateAttackButtons() {
        for (int i = 0; i < 4; i++) {
            Button btn = (Button) attackButtons.getChildren().get(i);
            btn.setText(getP1().getAttack(i).getName());
        }
    }

    private Image getPokemonImage(Pokemon p) {
        String name = p.getName().toLowerCase();
        URL url = getClass().getResource("/images/" + name + ".png");
        return (url != null) ? new Image(url.toExternalForm()) : null;
    }
}
