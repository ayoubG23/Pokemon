package com.example.pokemonproject.model.attacke;

import com.example.pokemonproject.model.pokemon.Status;
import com.example.pokemonproject.model.pokemon.Type;

//https://www.pokewiki.de/Aurorastrahl
public class Aurorastrahl extends Attacke {
    public Aurorastrahl() {
        name = "Aurorastrahl";
        beschreibung = "Regenbogenfarbener Strahl, der evtl. den ANGR.-Wert senkt.";
        typ = Type.Eis;
        dmg = 65;
        genau = 100;
        AP = 20;
        restAP = 20;
        buffI = new int[]{0, 0, 0, 0, 0};
        buffD = new int[]{-1, 0, 0, 0, 0};
        buffgenau = 20;
        spz = true;
        rück = 25;
        status = Status.NULL;
        statusgenau = 0;
        schreckgenau = 0;
    }
}
