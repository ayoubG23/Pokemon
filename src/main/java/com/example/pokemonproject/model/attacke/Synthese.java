package com.example.pokemonproject.model.attacke;

import com.example.pokemonproject.model.pokemon.Pokemon;
import com.example.pokemonproject.model.pokemon.Status;
import com.example.pokemonproject.model.pokemon.Type;

//https://www.pokewiki.de/Synthese
public class Synthese extends Attacke {
    public Synthese() {
        name = "Synthese";
        beschreibung = "Mit Hilfe der Sonne werden KP erneuert. Im Kampf wird die Hälfte aller KP erneuert.";
        typ = Type.Pflanze;
        dmg = 0;
        genau = 100;
        AP = 5;
        restAP = 5;
        buffI = new int[]{0, 0, 0, 0, 0};
        buffD = new int[]{0, 0, 0, 0, 0};
        buffgenau = 0;
        spz = true;
        rück = 0;
        status = Status.NULL;
        statusgenau = 0;
        schreckgenau = 0;
    }

    @Override
    public AttackeReturn attacke(Pokemon ich, Pokemon du) {
        AttackeReturn erg = new AttackeReturn();
        int rnd = (int) (Math.random() * 101);
        erg.heil = ich.getKP() / 2;
        erg.daneben = daneben.Getroffen;
        if (ich.getStatus() == Status.Paralysiert) {
            if (rnd >= 50) {
                erg.daneben = daneben.Paralysiert;
                erg.heil = 0;
            }
        }
        if(ich.getStatus()== Status.Schlaf){
            erg.heil = 0;
            erg.daneben = daneben.Schlaf;
        }
        return erg;
    }
}
