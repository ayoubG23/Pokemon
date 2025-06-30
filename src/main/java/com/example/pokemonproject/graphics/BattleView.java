package com.example.pokemonproject.graphics;

import com.example.pokemonproject.model.attacke.Attacke;
import com.example.pokemonproject.model.attacke.AttackeReturn;
import com.example.pokemonproject.model.attacke.daneben;
import com.example.pokemonproject.model.pokemon.Pokemon;
import com.example.pokemonproject.model.pokemon.Test;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.net.URL;
import java.util.List;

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
    private final Button[] attackButtons = new Button[4];
    private final Button switchButton = new Button("Switch Pokémon");
    private int p1Active = 0;
    private int p2Active = 0;
    private boolean gameOver = false;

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
        // Background image
        ImageView bgView = getBackgroundView();

        // Main content (foreground)
        VBox foreground = new VBox(10);
        foreground.setPadding(new Insets(15));

        // HP Info
        VBox p1Box = new VBox(p1NameLabel, p1HPLabel, p1HPBar);
        VBox p2Box = new VBox(p2NameLabel, p2HPLabel, p2HPBar);
        HBox hpInfo = new HBox(500, p1Box, p2Box);

        // Pokémon Images
        p1ImageView.setFitWidth(150);
        p1ImageView.setPreserveRatio(true);
        p2ImageView.setFitWidth(150);
        p2ImageView.setPreserveRatio(true);
        HBox imageRow = new HBox(450, p1ImageView, p2ImageView);

        // Attack buttons
        VBox attackButtonBox = new VBox(5);
        for (int i = 0; i < 4; i++) {
            int index = i;
            Button btn = new Button();
            btn.setOnAction(_ -> useAttack(getP1().getAttack(index)));
            attackButtons[i] = btn;
            attackButtonBox.getChildren().add(btn);
        }

        // Switch Button
        switchButton.setOnAction(_ -> switchP1Pokemon());

        // Log
        log.setEditable(false);
        log.setPrefHeight(200);

        // Update UI with initial Pokémon
        updatePokemonDisplay();
        updateAttackButtons();

        // Combine into foreground layout
        foreground.getChildren().addAll(
                hpInfo,
                imageRow,
                new Label("Choose Attack for " + getP1().getName() + ":"),
                attackButtonBox,
                switchButton,
                new Label("Battle Log:"),
                log
        );

        // Stack background and foreground
        StackPane stack = new StackPane(bgView, foreground);

        // Wrap in VBox in case you want to add menus/toolbars later
        VBox root = new VBox(stack);
        return root;
    }


    private ImageView getBackgroundView() {
        URL url = getClass().getResource("/images/background.png");
        if (url == null) return new ImageView();
        ImageView imageView = new ImageView(new Image(url.toExternalForm()));
        imageView.setFitWidth(1200);
        imageView.setFitHeight(1200);
        imageView.setPreserveRatio(true);
        return imageView;
    }

    private void useAttack(Attacke attack) {
        if (gameOver) return;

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

        updatePokemonDisplay();

        if (getP2().getTod()) {
            log.appendText(getP2().getName() + " fainted!\n");
            boolean found = false;
            for (int i = 0; i < p2Team.size(); i++) {
                if (i != p2Active && !p2Team.get(i).getTod()) {
                    p2Active = i;
                    log.appendText("AI switched to " + getP2().getName() + "\n");
                    found = true;
                    break;
                }
            }
            if (!found) {
                log.appendText("AI has no remaining Pokémon. You win!\n");
                endGame(true);
                return;
            }
        }

        updatePokemonDisplay();
        aiTurn();
    }

    private void aiTurn() {
        if (getP2().getTod() || gameOver) return;

        // Pick first available attack
        for (int i = 0; i < 4; i++) {
            Attacke atk = getP2().getAttack(i);
            if (atk.use()) {
                AttackeReturn result = atk.attacke(getP2(), getP1());
                Test.useAttacke(result, getP2(), getP1());
                log.appendText("AI used " + atk.getName() + "!\n");
                if (result.getDaneben() != daneben.Getroffen) {
                    log.appendText("Attack result: " + result.getDaneben() + "\n");
                }
                break;
            }
        }

        updatePokemonDisplay();

        if (getP1().getTod()) {
            log.appendText(getP1().getName() + " fainted!\n");
            boolean found = false;
            for (int i = 0; i < p1Team.size(); i++) {
                if (i != p1Active && !p1Team.get(i).getTod()) {
                    p1Active = i;
                    log.appendText("You switched to " + getP1().getName() + "\n");
                    found = true;
                    break;
                }
            }
            if (!found) {
                log.appendText("You have no remaining Pokémon. AI wins!\n");
                endGame(false);
            }
        }
    }

    private void switchP1Pokemon() {
        if (gameOver) return;

        int next = (p1Active + 1) % p1Team.size();
        if (!p1Team.get(next).getTod()) {
            p1Active = next;
            log.appendText("Player 1 switched to " + getP1().getName() + "\n");
            updatePokemonDisplay();
            aiTurn();
        } else {
            log.appendText("That Pokémon is fainted and cannot be used!\n");
        }
    }

    private void updatePokemonDisplay() {
        p1NameLabel.setText(getP1().getName());
        p2NameLabel.setText(getP2().getName());

        p1HPLabel.setText("HP: " + getP1().getLeben());
        p2HPLabel.setText("HP: " + getP2().getLeben());

        p1HPBar.setProgress(Math.max(0, getP1().getLeben() / (double) getP1().getKP()));
        p2HPBar.setProgress(Math.max(0, getP2().getLeben() / (double) getP2().getKP()));

        p1ImageView.setImage(getPokemonImage(getP1()));
        p2ImageView.setImage(getPokemonImage(getP2()));

        updateAttackButtons();
    }

    private void updateAttackButtons() {
        for (int i = 0; i < 4; i++) {
            Attacke atk = getP1().getAttack(i);
            Button btn = attackButtons[i];
            if (atk != null && !gameOver) {
                btn.setText(atk.getName());
                btn.setDisable(false);
            } else {
                btn.setText("---");
                btn.setDisable(true);
            }
        }

        switchButton.setDisable(gameOver);
    }

    private Image getPokemonImage(Pokemon p) {
        try {
            String name = p.getName().toLowerCase();
            URL url = getClass().getResource("/images/" + name + ".png");
            return url != null ? new Image(url.toExternalForm()) : null;
        } catch (Exception e) {
            System.err.println("Image load failed for: " + p.getName());
            return null;
        }
    }

    private void endGame(boolean playerWon) {
        gameOver = true;
        for (Button btn : attackButtons) {
            btn.setDisable(true);
        }
        switchButton.setDisable(true);

        // Show victory screen
        Stage stage = new Stage();
        VBox box = new VBox(10);
        box.setPadding(new Insets(20));
        String winner = playerWon ? " You " : " AI ";
        Label winLabel = new Label(winner + " win !");
        Button closeBtn = new Button("Close Game");
        closeBtn.setOnAction(e -> stage.close());
        box.getChildren().addAll(winLabel, closeBtn);
        Scene scene = new Scene(box, 200, 100);
        stage.setTitle("Game Over");
        stage.setScene(scene);
        stage.show();
    }
}
