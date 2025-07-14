package com.example.pokemonproject.model.attacke;

import com.example.pokemonproject.model.pokemon.Status;
import com.example.pokemonproject.model.pokemon.Type;

//https://www.pokewiki.de/Psychokinese
public class Psychokinese extends Attacke {
    public Psychokinese() {
        name = "Psychokinese";
        beschreibung = "Starke Psycho-Attacke, die dem Gegner Schaden zufügt. Senkt eventuell seine Spezialverteidigung um 1.";
        typ = Type.Psycho;
        dmg = 90;
        genau = 100;
        AP = 10;
        restAP = 10;
        buffI = new int[]{0, 0, 0, 0, 0};
        buffD = new int[]{0, 0, 0, -1, 0};
        buffgenau = 10;
        spz = true;
        rück = 0;
        status = Status.NULL;
        statusgenau = 0;
        schreckgenau = 0;
    }
}
