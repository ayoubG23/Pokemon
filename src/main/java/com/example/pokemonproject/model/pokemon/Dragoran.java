package com.example.pokemonproject.model.pokemon;

import com.example.pokemonproject.model.attacke.*;

//https://pokewiki.de/Bisaflor
public class Dragoran extends Pokemon {
    public Dragoran() {
        name = "Dragoran";
        dex = Dex.Dragoran;
        typP = Type.Drache;
        typS = Type.Flug;
        kp = 198;
        leben = kp;
        ang = 204;
        ver = 161;
        spang = 167;
        spver = 167;
        init = 145;
        buff = new double[]{0.0, 0.0, 0.0, 0.0, 0.0};
        status = Status.NULL;
        attacks = new Attacke[]{new Drachenstoss(), new Drachentanz(), new Orkan(), new Donnerschlag()};
        bild1 = "/images/dragoran1.png";
        bild2 = "/images/dragoran2.png";
    }
}
