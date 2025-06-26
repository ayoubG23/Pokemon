package com.example.pokemonproject.model.attacke;

import com.example.pokemonproject.model.pokemon.Status;
import com.example.pokemonproject.model.pokemon.Type;

//https://www.pokewiki.de/Aurorastrahl
public class Bodyslam extends Attacke {
    public Bodyslam() {
        name = "Bodyslam";
        beschreibung = "Eine NORMALE Attacke, die den Gegner mit einer Wahrscheinlichkeit von 1:4 paralysiert.";
        typ = Type.Normal;
        dmg = 85;
        genau = 100;
        AP = 15;
        restAP = 15;
        buffI = new int[]{0, 0, 0, 0, 0};
        buffD = new int[]{0, 0, 0, 0, 0};
        buffgenau = 0;
        spz = false;
        rück = 0;
        status = Status.Paralysiert;
        statusgenau = 25;
        schreckgenau = 0;
    }
}
