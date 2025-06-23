package com.example.pokemonproject.graphics;

import com.example.pokemonproject.model.attacke.Attacke;
import com.example.pokemonproject.model.attacke.AttackeReturn;
import com.example.pokemonproject.model.attacke.daneben;
import com.example.pokemonproject.model.pokemon.Glurak;
import com.example.pokemonproject.model.pokemon.Pokemon;
import com.example.pokemonproject.model.pokemon.Test;
import com.example.pokemonproject.model.pokemon.Turtok;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.jetbrains.annotations.NotNull;

import java.net.URL;

public class BattleView {
    private final TextArea log = new TextArea();
    private final Label p1HP = new Label("HP1");
    private final Label p2HP = new Label("HP2");

    private final Pokemon p1 = new Glurak(); // You can use selectors later
    private final Pokemon p2 = new Turtok();

    public VBox createContent() {
        VBox root = new VBox(10);
        root.setPadding(new Insets(15));

        // Top HP info
        HBox hpInfo = new HBox(20, new VBox(new Label(p1.getName()), p1HP), new VBox(new Label(p2.getName()), p2HP));
        updateHpDisplay();

        // Attack buttons
        VBox attackButtons = new VBox(5);
        for (int i = 0; i < 4; i++) {
            Attacke attack = p1.getAttack(i);
            Button btn = new Button(attack.getName());
            btn.setOnAction(_ -> useAttack(attack));
            attackButtons.getChildren().add(btn);
        }

        // Log
        log.setEditable(false);
        log.setPrefHeight(300);

        // Background Image
        ImageView view = getImageView();

        root.getChildren().addAll(
                hpInfo,
                new Label("Choose Attack for " + p1.getName() + ":"),
                attackButtons, new Label("Battle Log:"),
                log,
                view);
        return root;
    }

    @NotNull
    private ImageView getImageView() {
        URL url = getClass().getResource("/images/background.png");
        assert url != null;
        Image img = new Image(url.toExternalForm());
        ImageView imageView = new ImageView(img);
        imageView.setFitWidth(800);
        imageView.setFitHeight(600);
        imageView.setPreserveRatio(true);
        return imageView;
    }

    private void useAttack(Attacke attack) {
        if (!attack.use()) {
            log.appendText(p1.getName() + " has no AP for this attack.\n");
            return;
        }
        AttackeReturn result = attack.attacke(p1, p2);
        Test.useAttacke(result, p1, p2);
        log.appendText(p1.getName() + " used " + attack.getName() + "!\n");
        if (result.getDaneben() != daneben.Getroffen) {
            log.appendText("Attack result: " + result.getDaneben() + "\n");
        }
        updateHpDisplay();

        // Check for end
        if (p2.getTod()) {
            log.appendText(p2.getName() + " fainted! Game Over.\n");
        }
    }

    private void updateHpDisplay() {
        p1HP.setText("HP: " + p1.getLeben());
        p2HP.setText("HP: " + p2.getLeben());
    }
}
