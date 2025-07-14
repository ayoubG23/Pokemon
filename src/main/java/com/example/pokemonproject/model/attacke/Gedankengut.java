package com.example.pokemonproject.model.attacke;

import com.example.pokemonproject.model.pokemon.Status;
import com.example.pokemonproject.model.pokemon.Type;

//https://www.pokewiki.de/Aurorastrahl
public class Gedankengut extends Attacke {
    public Gedankengut() {
        name = "Gedankengut";
        beschreibung = "Erhöht den Spezial-Angriff und die Spezial-Verteidigung des Anwenders um 1.";
        typ = Type.Psycho;
        dmg = 0;
        genau = 100;
        AP = 20;
        restAP = 20;
        buffI = new int[]{0, 1, 0, 1, 0};
        buffD = new int[]{0, 0, 0, 0, 0};
        buffgenau = 100;
        spz = true;
        rück = 0;
        status = Status.NULL;
        statusgenau = 0;
        schreckgenau = 0;
    }
}
