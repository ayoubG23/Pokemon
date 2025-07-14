package com.example.pokemonproject.model.attacke;

import com.example.pokemonproject.model.pokemon.Status;
import com.example.pokemonproject.model.pokemon.Type;

//https://www.pokewiki.de/Aurorastrahl
public class Feuerschlag extends Attacke {
    public Feuerschlag() {
        name = "Feuerschlag";
        beschreibung = "Schlag, der dem Gegner eventuell Verbrennungen hinzufügt.";
        typ = Type.Feuer;
        dmg = 75;
        genau = 100;
        AP = 15;
        restAP = 15;
        buffI = new int[]{0, 0, 0, 0, 0};
        buffD = new int[]{0, 0, 0, 0, 0};
        buffgenau = 0;
        spz = false;
        rück = 0;
        status = Status.Brennt;
        statusgenau = 15;
        schreckgenau = 0;
    }
}
