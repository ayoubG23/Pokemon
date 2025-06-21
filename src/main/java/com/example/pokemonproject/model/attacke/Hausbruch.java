package com.example.pokemonproject.model.attacke;

import com.example.pokemonproject.model.pokemon.Status;
import com.example.pokemonproject.model.pokemon.Type;

//https://www.pokewiki.de/Hausbruch
public class Hausbruch extends Attacke {
    public Hausbruch() {
        name = "Hausbruch";
        beschreibung = "Senkt Vert. und Sp.-Vert., doch erhöht im Gegenzug Ang., Sp.-Ang. und Init. des Anwenders stark.";
        typ = Type.Normal;
        dmg = 0;
        genau = 100;
        AP = 15;
        restAP = 15;
        buffI = new int[]{2, -1, 2, -1, 2};
        buffD = new int[]{0, 0, 0, 0, 0};
        buffgenau = 100;
        spz = true;
        rück = 0;
        status = Status.NULL;
        statusgenau = 0;
        schreckgenau = 0;
    }
}