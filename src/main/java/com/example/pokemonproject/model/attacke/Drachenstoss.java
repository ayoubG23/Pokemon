package com.example.pokemonproject.model.attacke;

import com.example.pokemonproject.model.pokemon.Status;
import com.example.pokemonproject.model.pokemon.Type;

//https://www.pokewiki.de/Aurorastrahl
public class Drachenstoss extends Attacke {
    public Drachenstoss() {
        name = "Drachenstoß";
        beschreibung = "Fügt Gegner Schaden zu. Versetzt ihn ferner in den Zurückschrecken-Status, der ihn handlungsunfähig macht.";
        typ = Type.Drache;
        dmg = 100;
        genau = 75;
        AP = 10;
        restAP = 10;
        buffI = new int[]{0, 0, 0, 0, 0};
        buffD = new int[]{0, 0, 0, 0, 0};
        buffgenau = 0;
        spz = false;
        rück = 0;
        status = Status.NULL;
        statusgenau = 0;
        schreckgenau = 20;
    }
}
