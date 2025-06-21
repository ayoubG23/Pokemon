package com.example.pokemonproject.model.attacke;

import com.example.pokemonproject.model.pokemon.Status;
import com.example.pokemonproject.model.pokemon.Type;

//https://www.pokewiki.de/Blättersturm
public class Blaettersturm extends Attacke {
    public Blaettersturm() {
        name = "Blätterstrum";
        beschreibung = "Anw. erzeugt einen Sturm von scharfen Blättern. Rückstoß senkt Spez.-Angriff des Anwenders";
        typ = Type.Pflanze;
        dmg = 140;
        genau = 90;
        AP = 5;
        restAP = 5;
        buffI = new int[]{0, 0, 0, 0, 0};
        buffD = new int[]{0, 0, -2, 0, 0};
        buffgenau = 90;
        spz = false;
        rück = 0;
        status = Status.NULL;
        statusgenau = 0;
        schreckgenau = 0;
    }
}
