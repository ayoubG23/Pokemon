package com.example.pokemonproject.model.pokemon;

import com.example.pokemonproject.model.attacke.*;

//https://pokewiki.de/Gengar
public class Gengar extends Pokemon {
    public Gengar() {
        name = "Gengar";
        dex = Dex.Gengar;
        typP = Type.Geist;
        typS = Type.Gift;
        kp = 167;
        leben = kp;
        ang = 128;
        ver = 123;
        spang = 200;
        spver = 139;
        init = 178;
        buff = new double[]{0.0, 0.0, 0.0, 0.0, 0.0};
        status = Status.NULL;
        attacks = new Attacke[]{new Spukball(), new Finsteraura(), new Matschbombe(), new Hypnose()};
        bild1 = "/images/gengar1.png";
        bild2 = "/images/gengar2.png";
    }
}