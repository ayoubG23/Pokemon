package com.example.pokemonproject.model.attacke;

import com.example.pokemonproject.model.pokemon.Status;
import com.example.pokemonproject.model.pokemon.Type;

//https://www.pokewiki.de/Erdbeben
public class Nahkampf extends Attacke {
    public Nahkampf() {
        name = "Nahkampf";
        beschreibung = "Nahkampf-Attacke ohne Rücksicht auf Verluste. Senkt Ver. und Spezial-ver. des Anwenders.";
        typ = Type.Kampf;
        dmg = 120;
        genau = 100;
        AP = 5;
        restAP = 5;
        buffI = new int[]{0, -1, 0, -1, 0};
        buffD = new int[]{0, 0, 0, 0, 0};
        buffgenau = 0;
        spz = false;
        rück = 0;
        status = Status.NULL;
        statusgenau = 0;
        schreckgenau = 0;
    }
}
