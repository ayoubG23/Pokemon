package com.example.pokemonproject.model.attacke;

import com.example.pokemonproject.model.pokemon.Status;
import com.example.pokemonproject.model.pokemon.Type;

//https://www.pokewiki.de/Aurorastrahl
public class Orkan extends Attacke {
    public Orkan() {
        name = "Orkan";
        beschreibung = "Fügt dem Gegner Schaden zu und paralysiert ihn manchmal.";
        typ = Type.Flug;
        dmg = 110;
        genau = 70;
        AP = 10;
        restAP = 10;
        buffI = new int[]{0, 0, 0, 0, 0};
        buffD = new int[]{0, 0, 0, 0, 0};
        buffgenau = 0;
        spz = true;
        rück = 0;
        status = Status.Paralysiert;
        statusgenau = 30;
        schreckgenau = 0;
    }
}
