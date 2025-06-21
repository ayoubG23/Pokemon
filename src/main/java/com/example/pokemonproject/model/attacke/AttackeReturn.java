package com.example.pokemonproject.model.attacke;

import com.example.pokemonproject.model.pokemon.Status;

public class AttackeReturn {
    int gegdmg; //Schaden an Gegner
    int rück; //Schaden an sich selbst (Rückstoß)
    int heil; //Heilung an sich selbst
    int[] gegbuff; //buff an gegner (Ang-Init 0-4)
    int[] ichbuff; //buff an sich selbst
    Status status; //Gegner erhält status: Schlaf, Paralysiert, Gift,...
    boolean schreck; //Gegner schreckt zurück? true -> greift der Gegner nach mir an, greift der Gegner nicht an!
    daneben daneben; //Attacke ging daneben (Enum = Wie? für GUI)

    public AttackeReturn(int gegdmg, int rück, int heil, int[] gegbuff, int[] ichbuff, Status status, boolean schreck, daneben daneben) {
        this.daneben = daneben;
        this.gegbuff = gegbuff;
        this.gegdmg = gegdmg;
        this.heil = heil;
        this.ichbuff = ichbuff;
        this.rück = rück;
        this.schreck = schreck;
        this.status = status;
    }

    public AttackeReturn() {
        this.gegdmg = 0;
        this.rück = 0;
        this.heil = 0;
        this.gegbuff = new int[]{0, 0, 0, 0, 0};
        this.ichbuff = new int[]{0, 0, 0, 0, 0};
        this.status = Status.NULL;
        this.schreck = false;
        this.daneben = com.example.pokemonproject.model.attacke.daneben.Getroffen;
    }

    public int getGegDmg() {
        return gegdmg;
    }

    public int getRück() {
        return rück;
    }

    public int getHeil() {
        return heil;
    }

    public int[] getGegBuff() {
        return gegbuff;
    }

    public int[] getIchBuff() {
        return ichbuff;
    }

    public Status getStatus() {
        return status;
    }

    public boolean getSchreck() {
        return schreck;
    }

    public daneben getDaneben() {
        return daneben;
    }
}
