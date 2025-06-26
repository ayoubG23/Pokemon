package com.example.pokemonproject.model.attacke;

import com.example.pokemonproject.model.pokemon.Status;
import com.example.pokemonproject.model.pokemon.Type;

//https://www.pokewiki.de/Aurorastrahl
public class Pferdestaerke extends Attacke {
    public Pferdestaerke() {
        name = "Pferdestärke";
        beschreibung = "Der Anwender greift das Ziel mit einer heftigen Ganzkörper-Attacke an.";
        typ = Type.Boden;
        dmg = 95;
        genau = 95;
        AP = 10;
        restAP = 10;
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
