package com.example.pokemonproject.model.attacke;

import com.example.pokemonproject.model.pokemon.Pokemon;
import com.example.pokemonproject.model.pokemon.Status;
import com.example.pokemonproject.model.pokemon.Type;

//https://www.pokewiki.de/Aurorastrahl
public class Schnarcher extends Attacke {
    public Schnarcher() {
        name = "Schnarcher";
        beschreibung = "Attacke nur bei Schlaf nutzbar.";
        typ = Type.Normal;
        dmg = 50;
        genau = 100;
        AP = 15;
        restAP = 15;
        buffI = new int[]{0, 0, 0, 0, 0};
        buffD = new int[]{0, 0, 0, 0, 0};
        buffgenau = 0;
        spz = true;
        rück = 0;
        status = Status.NULL;
        statusgenau = 0;
        schreckgenau = 30;
    }

    @Override
    public AttackeReturn attacke(Pokemon ich, Pokemon du) {
        int rnd = (int) (Math.random() * 101);
        AttackeReturn erg = new AttackeReturn();
        erg.daneben = daneben.Getroffen;
        //https://www.pokewiki.de/Schaden
        if (ich.getStatus() == Status.Schlaf && (rnd <= genau || Type.angriff(typ, du.getTypP()) == 0 || Type.angriff(typ, du.getTypS()) == 0)) {
            erg.gegdmg = (int) ((double) (22 * dmg * (spz ? ich.getSpAng() : ich.getAng())) / (double) (50 * (spz ? du.getSpVer() : du.getVer())) * (ich.getTypP() == typ ? 1.5 : 1) * Type.angriff(typ, du.getTypP()) * Type.angriff(typ, du.getTypS()));
        } else {
            erg.gegdmg = 0;
            erg.daneben = Type.angriff(typ, du.getTypP()) == 0 || Type.angriff(typ, du.getTypS()) == 0 ? daneben.KeineWirkung : daneben.Ungenauigkeit;
        }
        //rückstoß
        erg.rück = rnd <= genau ? (int) ((double) erg.gegdmg * rück / 100.0) : 0;
        //HeilAttacken mit @Override
        erg.heil = 0;
        //buffs
        erg.gegbuff = rnd <= buffgenau ? buffD : new int[]{0, 0, 0, 0, 0};
        erg.ichbuff = rnd <= buffgenau ? buffI : new int[]{0, 0, 0, 0, 0};
        //status an gegner
        erg.status = rnd <= statusgenau ? status : Status.NULL;
        //Zurückschrecken
        erg.schreck = rnd <= schreckgenau;
        /*
         * ... (Vllt. kommt hier noch mehr)
         */
        return erg;
    }
}
