package com.example.pokemonproject.model.attacke;

import com.example.pokemonproject.model.pokemon.Status;
import com.example.pokemonproject.model.pokemon.Type;

//https://www.pokewiki.de/Erdbeben
public class Erdbeben extends Attacke {
    public Erdbeben() {
        name = "Erdbeben";
        beschreibung = "Diese Attacke verursacht Schaden, indem sie die Erde erbeben läßt. Gegen FLUG-Pokémon ist sie wirkungslos.";
        typ = Type.Boden;
        dmg = 100;
        genau = 100;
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
