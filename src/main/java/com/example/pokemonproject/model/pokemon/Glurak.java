package com.example.pokemonproject.model.pokemon;

import com.example.pokemonproject.model.attacke.*;

//https://pokewiki.de/Glurak
public class Glurak extends Pokemon {
    public Glurak() {
        name = "Glurak";
        dex = Dex.Glurak;
        typP = Type.Feuer;
        typS = Type.Flug;
        kp = 185;
        leben = kp;
        ang = 149;
        ver = 143;
        spang = 177;
        spver = 150;
        init = 167;
        buff = new double[]{0.0, 0.0, 0.0, 0.0, 0.0};
        status = Status.NULL;
        attacks = new Attacke[]{new Flammenwurf(), new Luftschnitt(), new Drachenklaue(), new Inferno()};
        bild1 = "/images/glurak1.png";
        bild2 = "/images/glurak2.png";
    }
}
