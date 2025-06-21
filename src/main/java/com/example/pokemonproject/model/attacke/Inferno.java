package com.example.pokemonproject.model.attacke;

import com.example.pokemonproject.model.pokemon.Status;
import com.example.pokemonproject.model.pokemon.Type;

//https://www.pokewiki.de/Inferno
public class Inferno extends Attacke {
    public Inferno() {
        name = "Inferno";
        beschreibung = "Schadet dem Gegner und versetzt in in Brand.";
        typ = Type.Feuer;
        dmg = 100;
        genau = 60; //bisschen besser gemacht
        AP = 5;
        restAP = 5;
        buffI = new int[]{0, 0, 0, 0, 0};
        buffD = new int[]{-2, 0, 0, 0, 0}; //Brennt ein Gegner, wird sein Angriff halbiert!
        buffgenau = 60;
        spz = true;
        rück = 0;
        status = Status.Brennt;
        statusgenau = 60;
        schreckgenau = 0;
    }
}
