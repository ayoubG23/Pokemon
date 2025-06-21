package com.example.pokemonproject.model.attacke;

import com.example.pokemonproject.model.pokemon.Status;
import com.example.pokemonproject.model.pokemon.Type;

//https://www.pokewiki.de/Luftschnitt
public class Luftschnitt extends Attacke {
    public Luftschnitt() {
        name = "Luftschnitt";
        beschreibung = "Fügt Gegner Schaden zu. Versetzt ihn eventuell in den Zurückschrecken-Status, der ihn handlungsunfähig macht.";
        typ = Type.Flug;
        dmg = 75;
        genau = 95;
        AP = 20;
        restAP = 20;
        buffI = new int[]{0, 0, 0, 0, 0};
        buffD = new int[]{0, 0, 0, 0, 0};
        buffgenau = 0;
        spz = true;
        rück = 0;
        status = Status.NULL;
        statusgenau = 0;
        schreckgenau = 30;
    }
}
