package com.example.pokemonproject.model.attacke;

import com.example.pokemonproject.model.pokemon.Status;
import com.example.pokemonproject.model.pokemon.Type;

//https://www.pokewiki.de/Kreuzschere
public class Kreuzschere extends Attacke {
    public Kreuzschere() {
        name = "Kreuzschere";
        beschreibung = "Der Anwender führt eine Attacke aus, die einer Scherenbewegung ähnelt.";
        typ = Type.Kampf;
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
