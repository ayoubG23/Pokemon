package com.example.pokemonproject.graphics;

import com.example.pokemonproject.StartGame;
import com.example.pokemonproject.model.attacke.Attacke;
import com.example.pokemonproject.model.attacke.AttackeReturn;
import com.example.pokemonproject.model.pokemon.*;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.net.URL;
import java.util.Objects;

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

    private final Team p1Team;
    private final Team p2Team;
    private final Button[] attackButtons = new Button[8];
    private final Bot bot;
    //private final Button switchButton = new Button("Switch Pokémon");
    private final ComboBox<Dex> switchButton;
    private boolean gameOver = false;
    private boolean freeSwitch = false;

    public BattleView(Team p1Team, Team p2Team) {
        this.p1Team = p1Team;
        this.p2Team = p2Team;
        switchButton = new ComboBox<Dex>(FXCollections.observableArrayList(p1Team.getDexs()));
        this.bot = new Bot(p2Team, p1Team);
    }

    private Pokemon getP1() {
        return p1Team.getAktuell();
    }

    private Pokemon getP2() {
        return p2Team.getAktuell();
    }

    public VBox createContent() {
        // Background image
        ImageView bgView = getBackgroundView();
        // Main content (foreground)
        VBox foreground = new VBox(10);
        foreground.setPadding(new Insets(15));

        //Farbe ändern von p2 schrift
        p2NameLabel.setStyle("-fx-text-fill: white;");
        p2HPLabel.setStyle("-fx-text-fill: white;");
        p1NameLabel.setStyle("-fx-text-fill: white;");
        p1HPLabel.setStyle("-fx-text-fill: white;");
        // HP Info
        VBox p1Box = new VBox(p1NameLabel, p1HPLabel, p1HPBar);
        VBox p2Box = new VBox(p2NameLabel, p2HPLabel, p2HPBar);


        // Pokémon Images
        p1ImageView.setFitWidth(250);
        p1ImageView.setPreserveRatio(true);
        p2ImageView.setFitWidth(150);
        p2ImageView.setPreserveRatio(true);
        //HBox imageRow = new HBox(450, p1ImageView, p2ImageView);
        //HBox hpInfo = new HBox(500, p1Box, p2Box);
        //HBox hp1 = new HBox(10, p1Box);
        //HBox play1 =  new HBox(10, p1ImageView);
        //HBox hp2 = new HBox(p2Box);
        //HBox play2 =  new HBox(p2ImageView);
        // Attack buttons
        HBox btnHB;
        VBox attackButtonBox = new VBox(5);
        for (int i = 0; i < 4; i++) {
            int index = i;
            Button btn = new Button();
            btn.setOnAction(_ -> useAttack(getP1().getAttack(index)));
            Button btni = new Button();
            btni.setOnAction(_ -> log.appendText("\n"+ getP1().getAttack(index).getBeschreibung() + "\n"+ "Typ: "+getP1().getAttack(index).getTyp().toString() +", Art: "+ (getP1().getAttack(index).getSpz() ? "Spezial\n": "Physisch\n") + "Angriff: "+getP1().getAttack(index).getDamage()+", Trefferquote: "+getP1().getAttack(index).getGenau()+ "\n" ));
            attackButtons[i] = btn;
            attackButtons[i+4] = btni;
            btnHB = new HBox(10,btn, btni);
            attackButtonBox.getChildren().add(btnHB);
        }

        // Switch Button
        Button btnP = new Button();
        btnP.setOnAction(_ -> log.appendText(textPokemon(getP1())));
        btnP.setText("i");
        switchButton.setOnAction(_ -> switchP1Pokemon(switchButton.getValue()));
        HBox switcher = new HBox(15, switchButton, btnP);

        // Log
        log.setEditable(false);
        log.setPrefHeight(200);

        //Versuch mit UI
        p2Box.setLayoutY(30);
        p2Box.setLayoutX(480);
        p2ImageView.setLayoutY(90);
        p2ImageView.setLayoutX(560);
        p1Box.setLayoutY(180);
        p1Box.setLayoutX(10);
        p1ImageView.setLayoutY(173);
        p1ImageView.setLayoutX(60);
        attackButtonBox.setLayoutY(0);
        switcher.setLayoutY(130);
        Pane pokeP = new Pane( p2ImageView, p2Box, p1ImageView, p1Box, attackButtonBox, switcher);

        // Update UI with initial Pokémon
        updatePokemonDisplay();
        updateAttackButtons();

        Label txt = new Label("Wähle eine Attacke oder wechsel dein Pokemon:");
        txt.setStyle("-fx-text-fill: white;");
        Label logtxt = new Label("Kampfverlauf:");
        logtxt.setStyle("-fx-text-fill: white;");
        // Combine into foreground layout
        foreground.getChildren().addAll(
                //hpInfo,
                //imageRow,
                txt,
                pokeP,
                //attackButtonBox,
                //switchButton,
                //hp2,play2,hp1,play1,
                logtxt,
                log
        );

        // Stack background and foreground
        StackPane stack = new StackPane(bgView, foreground);

        // making the background flexible
        bgView.fitWidthProperty().bind(stack.widthProperty());
        bgView.fitHeightProperty().bind(stack.heightProperty());

        // Wrap in VBox in case you want to add menus/toolbars later
        VBox root = new VBox(stack);
        return root;
    }


    private ImageView getBackgroundView() {
        URL url = getClass().getResource("/images/background2.png");
        if (url == null) return new ImageView();

        ImageView imageView = new ImageView(new Image(url.toExternalForm()));
        imageView.setPreserveRatio(false);

        // resize with parent StackPane
        imageView.setManaged(false);
        imageView.setFitWidth(0); //it grows dynamically
        imageView.setFitHeight(0);

        // it will be later bound
        return imageView;
    }

    private void useAttack(Attacke attack) {
        log.appendText("\n");
        if (gameOver) return;
        if (p1Team.getAktuell().getTod()) {
            log.appendText("Bitte wechsle noch ein anderes Pokemon ein!\n");
            return;
        }
        if (!attack.use()) {
            log.appendText(getP1().getName() + " hat keine AP mehr für die Attacke!\n");
            return;
        }

        Bot.Zug zug = bot.aiTurn(p1Team.getAktuell());
        if (zug == null) return;
        if (zug.isWecksel()) {
            if (p2Team.hasPokemon(zug.getDex())) {
                p2Team.setAktuell(zug.getDex());
                p2Team.getAktuell().eingewechselt();
                updatePokemonDisplay();
                log.appendText("Gegner wechselt zu " + p2Team.getAktuell().getName() + "\n");
                //sleep()
                updatePokemonDisplay();
                AttackeReturn result = attack.attacke(p1Team.getAktuell(), p2Team.getAktuell());
                log.appendText(p1Team.getAktuell().getName() + " setzt " + attack.getName() + " ein.\n");
                attackeAnwenden(result, p1Team.getAktuell(), p2Team.getAktuell());
                if (p2Team.getAktuell().getTod()) {
                    if (p2Team.checkTod()) {
                        endGame(true);
                    }
                    Pokemon wechsel = bot.wechsel(getP1());
                    p2Team.setAktuell(wechsel.getDex());
                    p2Team.getAktuell().eingewechselt();
                    updatePokemonDisplay();
                    log.appendText("Gegner wechselt zu " + p2Team.getAktuell().getName() + "\n");
                }
            }
            updatePokemonDisplay();
        }else {
            if (p1Team.getAktuell().getInit() >= p2Team.getAktuell().getInit()) {
                AttackeReturn result = attack.attacke(p1Team.getAktuell(), p2Team.getAktuell());
                log.appendText(p1Team.getAktuell().getName() + " setzt " + attack.getName() + " ein.\n");
                attackeAnwenden(result, p1Team.getAktuell(), p2Team.getAktuell());
                if (p2Team.getAktuell().getTod()) {
                    if (p2Team.checkTod()) {
                        endGame(true);
                    }
                    Pokemon wechsel = bot.wechsel(getP1());
                    p2Team.setAktuell(wechsel.getDex());
                    p2Team.getAktuell().eingewechselt();
                    updatePokemonDisplay();
                    log.appendText("Gegner wechselt zu " + p2Team.getAktuell().getName() + "\n");
                } else {
                    if (result.getSchreck()) {
                        log.appendText(getP2().getName() + " schreckt zurück\n");
                    } else {
                        result = zug.getAt().attacke(p2Team.getAktuell(), p1Team.getAktuell());
                        log.appendText(p2Team.getAktuell().getName() + " setzt " + zug.getAt().getName() + " ein.\n");
                        attackeAnwenden(result, p2Team.getAktuell(), p1Team.getAktuell());
                        if (p1Team.getAktuell().getTod()) {
                            if (p1Team.checkTod()) {
                                endGame(false);
                            }
                            updatePokemonDisplay();
                            updateAttackButtons();
                        }
                    }
                }
            } else {
                AttackeReturn result = zug.getAt().attacke(p2Team.getAktuell(), p1Team.getAktuell());
                log.appendText(p2Team.getAktuell().getName() + " setzt " + zug.getAt().getName() + " ein.\n");
                attackeAnwenden(result, p2Team.getAktuell(), p1Team.getAktuell());
                if (!p1Team.getAktuell().getTod()) {
                    if (result.getSchreck()) {
                        log.appendText(getP1().getName() + " schreckt zurück\n");
                    } else {
                        result = attack.attacke(p1Team.getAktuell(), p2Team.getAktuell());
                        log.appendText(p1Team.getAktuell().getName() + " setzt " + attack.getName() + " ein.\n");
                        attackeAnwenden(result, p1Team.getAktuell(), p2Team.getAktuell());
                        if (p2Team.getAktuell().getTod()) {
                            if (p2Team.checkTod()) {
                                endGame(true);
                            }
                            Pokemon wechsel = bot.wechsel(getP1());
                            p2Team.setAktuell(wechsel.getDex());
                            p2Team.getAktuell().eingewechselt();
                            updatePokemonDisplay();
                            log.appendText("Gegner wechselt zu " + p2Team.getAktuell().getName() + "\n");
                        }
                    }
                }
            }
        }
        String pS = p1Team.getAktuell().rundeStatus();
        if(pS != null){
            log.appendText(pS + "\n");
        }
        String gS = p2Team.getAktuell().rundeStatus();
        if(gS != null){
            log.appendText(gS + "\n");
        }
        if (p2Team.getAktuell().getTod()) {
            if (p2Team.checkTod()) {
                endGame(true);
            }
            Pokemon wechsel = bot.wechsel(getP1());
            p2Team.setAktuell(wechsel.getDex());
            p2Team.getAktuell().eingewechselt();
            updatePokemonDisplay();
            log.appendText("Gegner wechselt zu " + p2Team.getAktuell().getName() + "\n");
        }
        if (p1Team.getAktuell().getTod()) {
            if (p1Team.checkTod()) {
                endGame(false);
            }
            log.appendText("Wechsel dein Pokemon!\n ");
            freeSwitch = true;
            updatePokemonDisplay();
        }
        updatePokemonDisplay();
        updateAttackButtons();

        /*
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
         */

    }

    public boolean attackeAnwenden(AttackeReturn atret, Pokemon ich, Pokemon du) {
        switch (atret.getDaneben()) {
            case Getroffen:
                du.Damage(atret.getGegDmg());
                ich.Damage(atret.getRück());
                du.appBuff(atret.getGegBuff());
                buffDisp(atret.getGegBuff(), du.getName());
                ich.appBuff(atret.getIchBuff());
                buffDisp(atret.getIchBuff(), ich.getName());
                if (du.getStatus() != atret.getStatus() && atret.getStatus() != Status.NULL) {
                    log.appendText(du.getName() + " hat Status: " + atret.getStatus().toString() + "\n");
                }
                du.appStatus(atret.getStatus());
                ich.Heal(atret.getHeil());
                return atret.getSchreck();
            case Paralysiert:
                log.appendText(ich.getName() + " ist paralysiert und kann nicht angreifen.\n");
                //sleep()
                break;
            case Schlaf:
                log.appendText(ich.getName() + " schläft tief und fest.\n");
                //sleep()
                break;
            case Ungenauigkeit:
                log.appendText("Die Attacke von " + ich.getName() + " ging daneben.\n");
                //sleep()
                break;
            case KeineWirkung:
                log.appendText("Die Attacke von " + ich.getName() + " hat keine Wirkung.\n");
                //sleep()
                break;
            default:
                throw new AssertionError();
        }
        return false;
    }

    public void buffDisp(int[] buff, String name) {
        if (buff[0] != 0) {
            switch (buff[0]) {
                case -2:
                    log.appendText("Der Angriff von " + name + " sinkt stark!\n");
                    //sleep()
                    break;
                case -1:
                    log.appendText("Der Angriff von " + name + " sinkt.\n");
                    //sleep()
                    break;
                case 1:
                    log.appendText("Der Angriff von " + name + " steigt.\n");
                    //sleep()
                    break;
                case 2:
                    log.appendText("Der Angriff von " + name + " steigt stark.\n");
                    //sleep()
                    break;
            }
        }
        if (buff[1] != 0) {
            switch (buff[1]) {
                case -2:
                    log.appendText("Die Verteidigung von " + name + " sinkt stark!\n");
                    //sleep()
                    break;
                case -1:
                    log.appendText("Die Verteidigung von " + name + " sinkt.\n");
                    //sleep()
                    break;
                case 1:
                    log.appendText("Die Verteidigung von " + name + " steigt.\n");
                    //sleep()
                    break;
                case 2:
                    log.appendText("Die Verteidigung von " + name + " steigt stark.\n");
                    //sleep()
                    break;
            }
        }
        if (buff[2] != 0) {
            switch (buff[2]) {
                case -2:
                    log.appendText("Der Spezial-Angriff von " + name + " sinkt stark!\n");
                    //sleep()
                    break;
                case -1:
                    log.appendText("Der Spezial-Angriff von " + name + " sinkt.\n");
                    //sleep()
                    break;
                case 1:
                    log.appendText("Der Spezial-Angriff von " + name + " steigt.\n");
                    //sleep()
                    break;
                case 2:
                    log.appendText("Der Spezial-Angriff von " + name + " steigt stark.\n");
                    //sleep()
                    break;
            }
        }
        if (buff[3] != 0) {
            switch (buff[3]) {
                case -2:
                    log.appendText("Die Spezial-Verteidigung von " + name + " sinkt stark!\n");
                    //sleep()
                    break;
                case -1:
                    log.appendText("Die Spezial-Verteidigung von " + name + " sinkt.\n");
                    //sleep()
                    break;
                case 1:
                    log.appendText("Die Spezial-Verteidigung von " + name + " steigt.\n");
                    //sleep()
                    break;
                case 2:
                    log.appendText("Die Spezial-Verteidigung von " + name + " steigt stark.\n");
                    //sleep()
                    break;
            }
        }
        if (buff[4] != 0) {
            switch (buff[4]) {
                case -2:
                    log.appendText("Die Initiative von " + name + " sinkt stark!\n");
                    //sleep()
                    break;
                case -1:
                    log.appendText("Die Initiative von " + name + " sinkt.\n");
                    //sleep()
                    break;
                case 1:
                    log.appendText("Die Initiative von " + name + " steigt.\n");
                    //sleep()
                    break;
                case 2:
                    log.appendText("Die Initiative von " + name + " steigt stark.\n");
                    //sleep()
                    break;
            }
        }
    }
     public String textPokemon(Pokemon p) {
        String erg = "\nTyp: " +p.getTypP().toString() + (p.getTypS() != Type.NULL ? " "+p.getTypS().toString() : "");
        erg += "\nAngriff: "+ p.getRealAng();
        if(p.getRealAng() != p.getAng()) erg+=" ("+p.getAng()+")";
        erg += ", Verteidigung: "+ p.getRealVer();
        if(p.getRealVer() != p.getVer()) erg+=" ("+p.getVer()+")";
        erg += "\nSP-Angriff: "+ p.getRealSpAng();
        if(p.getRealSpAng() != p.getSpAng()) erg+=" ("+p.getSpAng()+")";
        erg += ", SP-Verteidigung: "+ p.getRealSpVer();
        if(p.getRealSpVer() != p.getSpVer()) erg+=" ("+p.getSpVer()+")";
        erg += "\nInit: "+ p.getRealInit();
        if(p.getRealInit() != p.getInit()) erg+=" ("+p.getInit()+")";
        erg+="\n";
        return erg;
    }
    /*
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

     */

    private boolean switchP1Pokemon(Dex dex) {
        if (gameOver) return false;
        log.appendText("\n");
        Pokemon pokemon = p1Team.getPokemon(dex);
        if (pokemon == null) {
            log.appendText("Irgendetwas läuft hier schief :(\n");
            return false;
        }
        if(p1Team.getAktuell().getDex() == dex){
            log.appendText("Das Pokemon ist schon eingewechselt.\n");
            return false;
        }
        if (!pokemon.getTod()) {
            Bot.Zug zug = bot.aiTurn(p1Team.getAktuell());
            p1Team.setAktuell(dex);
            log.appendText("Du wechselst zu: " + p1Team.getAktuell().getName() + "\n");
            updatePokemonDisplay();
            if(!freeSwitch) {
                if (zug == null) return true;
                if (zug.isWecksel()) {
                    if (p2Team.hasPokemon(zug.getDex())) {
                        p2Team.setAktuell(zug.getDex());
                        p2Team.getAktuell().eingewechselt();
                        updatePokemonDisplay();
                        log.appendText("Gegner wechselt zu " + p2Team.getAktuell().getName() + "\n");
                        //sleep()
                        updatePokemonDisplay();
                    }
                } else {
                    AttackeReturn result = zug.getAt().attacke(p2Team.getAktuell(), p1Team.getAktuell());
                    log.appendText(p2Team.getAktuell().getName() + " setzt " + zug.getAt().getName() + " ein.\n");
                    attackeAnwenden(result, p2Team.getAktuell(), p1Team.getAktuell());
                    if (p1Team.getAktuell().getTod()) {
                        if (p1Team.checkTod()) {
                            endGame(false);
                        }
                        log.appendText("Wechsel dein Pokemon!\n");
                        freeSwitch = true;
                        updatePokemonDisplay();
                        updateAttackButtons();
                    }
                }
            }else{
                freeSwitch = false;
            }
            String pS = p1Team.getAktuell().rundeStatus();
            if(pS != null){
                log.appendText(pS + "\n");
            }
            String gS = p2Team.getAktuell().rundeStatus();
            if(gS != null){
                log.appendText(gS + "\n");
            }
            updatePokemonDisplay();
            updateAttackButtons();
            return true;
        } else {
            log.appendText("Das Pokemon ist außer Gefecht gesetzt worden!\n");
            return false;
        }
    }

    private void updatePokemonDisplay() {
        p1NameLabel.setText(getP1().getName());
        p2NameLabel.setText(getP2().getName());

        p1HPLabel.setText("HP: " + getP1().getLeben());
        p2HPLabel.setText("HP: " + getP2().getLeben());

        p1HPBar.setProgress(Math.max(0, getP1().getLeben() / (double) getP1().getKP()));
        p2HPBar.setProgress(Math.max(0, getP2().getLeben() / (double) getP2().getKP()));


        p1ImageView.setImage(new Image(Objects.requireNonNull(getClass().getResource(getP1().getBild1())).toExternalForm()));
        p2ImageView.setImage(new Image(Objects.requireNonNull(getClass().getResource(getP2().getBild2())).toExternalForm()));


        updateAttackButtons();
    }

    private void updateAttackButtons() {
        for (int i = 0; i < 4; i++) {
            Attacke atk = getP1().getAttack(i);
            Button btn = attackButtons[i];
            Button btni = attackButtons[i+4];
            if (atk != null && !gameOver) {
                btn.setText(atk.getName());
                btn.setDisable(false);
                btni.setText("i");
                btni.setDisable(false);
            } else {
                btn.setText("---");
                btn.setDisable(true);
                btni.setText(":(");
                btni.setDisable(true);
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
        String winner = playerWon ? "Du hast " : "Der Gegner hat ";
        Label winLabel = new Label(winner + "gewonnen!!");
        Button closeBtn = new Button("Nochmal!");
        closeBtn.setOnAction(e -> {
            stage.close();
            StartGame.restartGame();
        });
        box.getChildren().addAll(winLabel, closeBtn);
        Scene scene = new Scene(box, 200, 100);
        stage.setTitle("Game Over!");
        stage.setScene(scene);
        stage.show();
    }
}
