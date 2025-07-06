package com.example.pokemonproject.model.attacke;

import com.example.pokemonproject.model.pokemon.Pokemon;
import com.example.pokemonproject.model.pokemon.Status;
import com.example.pokemonproject.model.pokemon.Type;

public abstract class Attacke {
    /*
     *
     */
    String name;
    String beschreibung;
    Type typ;
    int dmg;
    int genau;
    int AP;
    int restAP;
    int[] buffI; //Buff Ich Pokemon
    int[] buffD; //Buff Du Pokemon
    int buffgenau;
    boolean spz; //Normale Attacke oder Spezial Attacke?
    int rück; // Rückstoß bei Attacke (0-100)(%)
    Status status; //Schlaf, Gift, Paralysiert,...
    int statusgenau;
    int schreckgenau; //Greift ein Pokemon ZUERST an und der Gegner schreckt zurück, dann wird die Attacke vom Gegner übersprungen


    /*
     * Berechnet generell die Folgen einer Attacke, anhand seiner Parameter. (Schnelle Erstellung von Attacken)
     * Für speziellere Attacken bitte mit @Override in der eigenen Klasse, beachte, dass AttackeReturn voll gefüllt sein sollte für Fehlerprävention
     */
    public AttackeReturn attacke(Pokemon ich, Pokemon du) {
        int rnd = (int) (Math.random() * 101);
        AttackeReturn erg = new AttackeReturn();
        erg.daneben = daneben.Getroffen;
        //https://www.pokewiki.de/Schaden

        if (rnd <= genau && Type.angriff(typ, du.getTypP()) != 0 && Type.angriff(typ, du.getTypS()) != 0) {
            erg.gegdmg = (int) ((double) (22 * dmg * (spz ? ich.getSpAng() : ich.getAng())) / (double) (50 * (spz ? du.getSpVer() : du.getVer())) * (ich.getTypP() == typ ? 1.5 : 1) * Type.angriff(typ, du.getTypP()) * Type.angriff(typ, du.getTypS()));
        } else {
            erg.gegdmg = 0;

            erg.daneben = (Type.angriff(typ, du.getTypP()) == 0) || (Type.angriff(typ, du.getTypS()) == 0) ? daneben.KeineWirkung : daneben.Ungenauigkeit;
        }
        //System.out.println(this.name+ " dmg: " + erg.gegdmg + " getroffen: " + erg.daneben.toString() + "\n"+ (Type.angriff(typ, du.getTypP()) == 0) + " " + (Type.angriff(typ, du.getTypS()) == 0));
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
        //Falls paralysiert oder Schlaf, dann attacke wirkungslos
        if (ich.getStatus() == Status.Paralysiert) {
            if (rnd >= 50) {
                erg.daneben = daneben.Paralysiert;
                erg.gegdmg = 0;
                erg.rück = 0;
                erg.gegbuff = new int[]{0, 0, 0, 0, 0};
                erg.ichbuff = new int[]{0, 0, 0, 0, 0};
                erg.schreck = false;
            }
        } else if (ich.getStatus() == Status.Schlaf) {
            erg.daneben = daneben.Schlaf;
            erg.gegdmg = 0;
            erg.rück = 0;
            erg.gegbuff = new int[]{0, 0, 0, 0, 0};
            erg.ichbuff = new int[]{0, 0, 0, 0, 0};
            erg.schreck = false;
        }
        /*
         * ... (Vllt. kommt hier noch mehr)
         */
        return erg;
    }

    public boolean use() {
        if (restAP == 0) {
            return false;
        }
        restAP--;
        return true;
    }

    public String getName() {
        return name;
    }

    public String getBeschreibung() {
        return beschreibung;
    }

    public int getDamage() {
        return dmg;
    }

    public int getGenau() {
        return genau;
    }

    public int getAP() {
        return AP;
    }

    public int getRestAP() {
        return restAP;
    }

    public int[] getBuffI() {
        return buffI;
    }

    public int[] getBuffD() {
        return buffD;
    }

    public boolean getSpz() {
        return spz;
    }

    public int getRück() {
        return rück;
    }

    public Type getTyp() {
        return typ;
    }
}
