package com.example.pokemonproject.model.pokemon;

import com.example.pokemonproject.model.attacke.*;

//https://pokewiki.de/Guardevoir
public class Guardevoir extends Pokemon {
    public Guardevoir() {
        name = "Gengar";
        dex = Dex.Guardevoir;
        typP = Type.Psycho;
        typS = Type.NULL;
        kp = 175;
        leben = kp;
        ang = 128;
        ver = 123;
        spang = 194;
        spver = 183;
        init = 145;
        buff = new double[]{0.0, 0.0, 0.0, 0.0, 0.0};
        status = Status.NULL;
        attacks = new Attacke[]{new Psychokinese(), new Gedankengut(), new Spukball(), new Feuerschlag()};
        bild1 = "/images/guardevoir1.png";
        bild2 = "/images/guardevoir2.png";
    }
}