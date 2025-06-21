package com.example.pokemonproject.model.attacke;

import com.example.pokemonproject.model.pokemon.Status;
import com.example.pokemonproject.model.pokemon.Type;

//https://www.pokewiki.de/Finsteraura
public class Finsteraura extends Attacke {
    public Finsteraura() {
        name = "Finsteraura";
        beschreibung = "Anwender greift mit fürchterlicher Aura schlechter Gedanken an. Gegner schreckt eventuell zurück.";
        typ = Type.Unlicht;
        dmg = 80;
        genau = 100;
        AP = 15;
        restAP = 15;
        buffI = new int[]{0, 0, 0, 0, 0};
        buffD = new int[]{0, 0, 0, 0, 0};
        buffgenau = 0;
        spz = true;
        rück = 0;
        status = Status.NULL;
        statusgenau = 0;
        schreckgenau = 20;
    }
}