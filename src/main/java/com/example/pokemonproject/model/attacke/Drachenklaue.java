package com.example.pokemonproject.model.attacke;


import com.example.pokemonproject.model.pokemon.Status;
import com.example.pokemonproject.model.pokemon.Type;

//https://www.pokewiki.de/Drachenklaue
public class Drachenklaue extends Attacke {
    public Drachenklaue() {
        name = "Drachenklaue";
        beschreibung = "Der Gegner wird mit riesegen, scharfen Klauen stark verletzt.";
        typ = Type.Drache;
        dmg = 80;
        genau = 100;
        AP = 15;
        restAP = 15;
        buffI = new int[]{0, 0, 0, 0, 0};
        buffD = new int[]{0, 0, 0, 0, 0};
        buffgenau = 0;
        spz = false;
        rück = 0;
        status = Status.NULL;
        statusgenau = 0;
        schreckgenau = 0;
    }
}