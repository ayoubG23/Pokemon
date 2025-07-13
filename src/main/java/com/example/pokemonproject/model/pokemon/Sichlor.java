package com.example.pokemonproject.model.pokemon;

import com.example.pokemonproject.model.attacke.*;

//https://pokewiki.de/Bisaflor
public class Sichlor extends Pokemon {
    public Sichlor() {
        name = "Sichlor";
        dex = Dex.Sichlor;
        typP = Type.Käfer;
        typS = Type.Flug;
        kp = 177;
        leben = kp;
        ang = 178;
        ver = 145;
        spang = 117;
        spver = 145;
        init = 172;
        buff = new double[]{0.0, 0.0, 0.0, 0.0, 0.0};
        status = Status.NULL;
        attacks = new Attacke[]{new Nahkampf(), new Luftschnitt(), new Kreuzschere(), new Schwerttanz()};
        bild1 = "/images/sichlor1.png";
        bild2 = "/images/sichlor2.png";
    }
}
