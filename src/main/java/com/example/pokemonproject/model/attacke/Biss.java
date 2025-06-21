package com.example.pokemonproject.model.attacke;

import com.example.pokemonproject.model.pokemon.Status;
import com.example.pokemonproject.model.pokemon.Type;

//https://www.pokewiki.de/Biss
public class Biss extends Attacke {
    public Biss() {
        name = "Biss";
        beschreibung = "Beißt zu und lässt den Gegner evtl. zurückschrecken.";
        typ = Type.Unlicht;
        dmg = 60;
        genau = 100;
        AP = 25;
        restAP = 25;
        buffI = new int[]{0, 0, 0, 0, 0};
        buffD = new int[]{0, 0, 0, 0, 0};
        buffgenau = 0;
        spz = false;
        rück = 0;
        status = Status.NULL;
        statusgenau = 0;
        schreckgenau = 30;
    }
}