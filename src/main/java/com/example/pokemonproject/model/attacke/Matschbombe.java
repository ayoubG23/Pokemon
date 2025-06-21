package com.example.pokemonproject.model.attacke;

import com.example.pokemonproject.model.pokemon.Status;
import com.example.pokemonproject.model.pokemon.Type;

//https://www.pokewiki.de/Matschbombe
public class Matschbombe extends Attacke {
    public Matschbombe() {
        name = "Matschbombe";
        beschreibung = "Spritzt eine Menge Wasser mit Hpchdruck auf den Gegner.";
        typ = Type.Gift;
        dmg = 90;
        genau = 100;
        AP = 10;
        restAP = 10;
        buffI = new int[]{0, 0, 0, 0, 0};
        buffD = new int[]{0, 0, 0, 0, 0};
        buffgenau = 0;
        spz = true;
        rück = 0;
        status = Status.Vergiftet;
        statusgenau = 30;
        schreckgenau = 0;
    }
}