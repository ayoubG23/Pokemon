package com.example.pokemonproject.model.attacke;

import com.example.pokemonproject.model.pokemon.Pokemon;
import com.example.pokemonproject.model.pokemon.Status;
import com.example.pokemonproject.model.pokemon.Type;

//https://www.pokewiki.de/Hypnose
public class Erholung extends Attacke {
    public Erholung() {
        name = "Erholung";
        beschreibung = "Schlafen für Erholung.";
        typ = Type.Psycho;
        dmg = 0;
        genau = 100;
        AP = 10;
        restAP = 10;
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
        erg.daneben = daneben.KeineWirkung;
        if(ich.getStatus() != Status.Schlaf && ich.getKP() != ich.getLeben()) {
            erg.heil = ich.getKP();
            ich.setStatus(Status.Schlaf);
            erg.daneben = daneben.Getroffen;
        }
        return erg;
    }
}