package com.example.pokemonproject.model.attacke;

import com.example.pokemonproject.model.pokemon.Status;
import com.example.pokemonproject.model.pokemon.Type;

//https://www.pokewiki.de/Schwerttanz
public class Schwerttanz extends Attacke {
    public Schwerttanz() {
        name = "Schwerttanz";
        beschreibung = "Tanz, erhöht ANGR-Wert stark.";
        typ = Type.Normal;
        dmg = 0;
        genau = 100;
        AP = 30;
        restAP = 30;
        buffI = new int[]{2, 0, 0, 0, 0};
        buffD = new int[]{0, 0, 0, 0, 0};
        buffgenau = 100;
        spz = true;
        rück = 0;
        status = Status.NULL;
        statusgenau = 0;
        schreckgenau = 0;
    }
}