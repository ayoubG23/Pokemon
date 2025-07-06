package com.example.pokemonproject.model.pokemon;

import com.example.pokemonproject.model.attacke.*;

//https://pokewiki.de/Turtok
public class Turtok extends Pokemon {
    public Turtok() {
        name = "Turtok";
        dex = Dex.Turtok;
        typP = Type.Wasser;
        typS = Type.NULL;
        kp = 186;
        leben = kp;
        ang = 148;
        ver = 167;
        spang = 150;
        spver = 172;
        init = 143;
        buff = new double[]{0.0, 0.0, 0.0, 0.0, 0.0};
        status = Status.NULL;
        attacks = new Attacke[]{new Hydropumpe(), new Biss(), new Hausbruch(), new Fontraenen()};
        bild1 = "/images/turtok1.png";
        bild2 = "/images/turtok2.png";
    }
}