package com.example.pokemonproject.model.attacke;

import com.example.pokemonproject.model.pokemon.Status;
import com.example.pokemonproject.model.pokemon.Type;

//https://www.pokewiki.de/Hydropumpe
public class Hydropumpe extends Attacke {
    public Hydropumpe() {
        name = "Hydropumpe";
        beschreibung = "Spritzt eine Menge Wasser mit Hochdruck auf den Gegner.";
        typ = Type.Wasser;
        dmg = 110;
        genau = 80;
        AP = 5;
        restAP = 5;
        buffI = new int[]{0, 0, 0, 0, 0};
        buffD = new int[]{0, 0, 0, 0, 0};
        buffgenau = 0;
        spz = true;
        rück = 0;
        status = Status.NULL;
        statusgenau = 0;
        schreckgenau = 0;
    }
}