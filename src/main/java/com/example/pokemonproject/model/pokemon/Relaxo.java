package com.example.pokemonproject.model.pokemon;

import com.example.pokemonproject.model.attacke.*;

//https://pokewiki.de/Bisaflor
public class Relaxo extends Pokemon {
    public Relaxo() {
        name = "Relaxo";
        dex = Dex.Relaxo;
        typP = Type.Normal;
        typS = Type.NULL;
        kp = 267;
        leben = kp;
        ang = 178;
        ver = 128;
        spang = 128;
        spver = 178;
        init = 90;
        buff = new double[]{0.0, 0.0, 0.0, 0.0, 0.0};
        status = Status.NULL;
        attacks = new Attacke[]{new Bodyslam(), new Schnarcher(), new Pferdestaerke(), new Erholung()};
        bild1 = "/images/relaxo1.png";
        bild2 =  "/images/relaxo2.png";
    }
}
