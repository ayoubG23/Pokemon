package com.example.pokemonproject.model.attacke;

import com.example.pokemonproject.model.pokemon.Status;
import com.example.pokemonproject.model.pokemon.Type;

//https://www.pokewiki.de/Säure
public class Saeure extends Attacke {
    public Saeure() {
        name = "Säure";
        beschreibung = "Versprüht ätzende Flüßigkeit, die evtl. die SP.VERT. senkt.";
        typ = Type.Gift;
        dmg = 40;
        genau = 100;
        AP = 30;
        restAP = 30;
        buffI = new int[]{0, 0, 0, 0, 0};
        buffD = new int[]{0, 0, 0, -1, 0};
        buffgenau = 25;
        spz = true;
        rück = 0;
        status = Status.NULL;
        statusgenau = 0;
        schreckgenau = 0;
    }
}
