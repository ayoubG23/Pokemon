package com.example.pokemonproject.model.pokemon;

import com.example.pokemonproject.model.attacke.*;

//https://pokewiki.de/Bisaflor
public class Bisaflor extends Pokemon {
    public Bisaflor() {
        name = "Bisaflor";
        dex = Dex.Bisaflor;
        typP = Type.Pflanze;
        typS = Type.Gift;
        kp = 187;
        leben = kp;
        ang = 147;
        ver = 148;
        spang = 148;
        spver = 167;
        init = 145;
        buff = new double[]{0.0, 0.0, 0.0, 0.0, 0.0};
        status = Status.NULL;
        attacks = new Attacke[]{new Matschbombe(), new Blaettersturm(), new Schlafpuder(), new Synthese()};
        bild1 = "/images/bisaflor1.png";
        bild2 = "/images/bisaflor2.png";
    }
}
