package com.example.pokemonproject.model.attacke;

import com.example.pokemonproject.model.pokemon.Status;
import com.example.pokemonproject.model.pokemon.Type;

//https://www.pokewiki.de/Bodycheck
public class Bodycheck extends Attacke {
    public Bodycheck() {
        name = "Bodycheck";
        beschreibung = "Rücksichtlose Attacke, bei der sich der Angreifer selbst verletzt.";
        typ = Type.Normal;
        dmg = 90;
        genau = 85;
        AP = 20;
        restAP = 20;
        buffI = new int[]{0, 0, 0, 0, 0};
        buffD = new int[]{0, 0, 0, 0, 0};
        buffgenau = 0;
        spz = false;
        rück = 25;
        status = Status.NULL;
        statusgenau = 0;
        schreckgenau = 0;
    }
}
