package com.example.pokemonproject.model.attacke;

import com.example.pokemonproject.model.pokemon.Status;
import com.example.pokemonproject.model.pokemon.Type;

//https://www.pokewiki.de/Hypnose
public class Hypnose extends Attacke {
    public Hypnose() {
        name = "Hypnose";
        beschreibung = "Hypno-Attacke, die Gegner evtl. in Schlaf versetzt.";
        typ = Type.Psycho;
        dmg = 0;
        genau = 60;
        AP = 20;
        restAP = 20;
        buffI = new int[]{0, 0, 0, 0, 0};
        buffD = new int[]{0, 0, 0, 0, 0};
        buffgenau = 0;
        spz = false;
        rück = 0;
        status = Status.Schlaf;
        statusgenau = 100;
        schreckgenau = 0;
    }
}