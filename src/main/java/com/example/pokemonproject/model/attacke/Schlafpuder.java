package com.example.pokemonproject.model.attacke;

import com.example.pokemonproject.model.pokemon.Status;
import com.example.pokemonproject.model.pokemon.Type;

//https://www.pokewiki.de/Schlafpuder
public class Schlafpuder extends Attacke {
    public Schlafpuder() {
        name = "Schlafpuder";
        beschreibung = "Diese Attacke lässt den Gegner für mehrere Runden schlafen.";
        typ = Type.Pflanze;
        dmg = 0;
        genau = 75;
        AP = 15;
        restAP = 15;
        buffI = new int[]{0, 0, 0, 0, 0};
        buffD = new int[]{0, 0, 0, 0, 0};
        buffgenau = 0;
        spz = true;
        rück = 0;
        status = Status.Schlaf;
        statusgenau = 75;
        schreckgenau = 0;
    }
}