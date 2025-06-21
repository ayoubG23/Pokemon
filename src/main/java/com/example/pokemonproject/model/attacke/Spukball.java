package com.example.pokemonproject.model.attacke;


import com.example.pokemonproject.model.pokemon.Status;
import com.example.pokemonproject.model.pokemon.Type;

//https://www.pokewiki.de/Spukball
public class Spukball extends Attacke {
    public Spukball() {
        name = "Spukball";
        beschreibung = "GEIST-Attacke. Die Wahrscheinlichkeit, die gegn. SPEZ.VER. zu reduzieren, liegt bei 1:5.";
        typ = Type.Geist;
        dmg = 80;
        genau = 100;
        AP = 15;
        restAP = 15;
        buffI = new int[]{0, 0, 0, 0, 0};
        buffD = new int[]{0, 0, 0, -1, 0};
        buffgenau = 20;
        spz = true;
        rück = 0;
        status = Status.NULL;
        statusgenau = 0;
        schreckgenau = 0;
    }
}