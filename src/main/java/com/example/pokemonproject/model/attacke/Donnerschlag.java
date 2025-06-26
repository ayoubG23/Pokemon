package com.example.pokemonproject.model.attacke;

import com.example.pokemonproject.model.pokemon.Status;
import com.example.pokemonproject.model.pokemon.Type;

//https://www.pokewiki.de/Aurorastrahl
public class Donnerschlag extends Attacke {
    public Donnerschlag() {
        name = "Donnerschlag";
        beschreibung = "Eine spezielle ELEKTRO-Attacke, die den Gegner mit einer Wahrscheinlichkeit von 15% paralysiert.";
        typ = Type.Eis;
        dmg = 75;
        genau = 100;
        AP = 15;
        restAP = 15;
        buffI = new int[]{0, 0, 0, 0, 0};
        buffD = new int[]{0, 0, 0, 0, 0};
        buffgenau = 0;
        spz = false;
        rück = 0;
        status = Status.Paralysiert;
        statusgenau = 15;
        schreckgenau = 0;
    }
}
