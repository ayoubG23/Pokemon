package com.example.pokemonproject.model.pokemon;

import com.example.pokemonproject.model.attacke.Attacke;

public abstract class Pokemon {
    /*
     *
     */
    String name;
    Dex dex;
    Type typP; //Primärtyp
    Type typS; //Sekundärtyp

    // Statuswerte, nicht veränderbar
    int kp;
    int ang;
    int ver;
    int spang;
    int spver;
    int init; // > greift zuerst an
    // veränderbare
    int leben;
    double[] buff = new double[5]; // Attacken können Statuswerte verändern
    boolean tod;
    Status status;
    int statCount = 0;

    Attacke[] attacks;


    String bild1; //bild hinten
    String bild2; //bild vorne

    public void Damage(int dmg) {
        leben = leben - dmg;
        if (leben <= 0) {
            leben = 0;
            tod = true;
        }
    }

    public void Heal(int h) {
        if (!tod) {
            leben += h;
            if (leben > kp) {
                leben = kp;
            }
        }
    }

    public void appBuff(int[] anw) {
        if (buff.length != 5) {
            System.out.println("FEHLER! Buffanwendung hat nicht länge 6!");
            return;
        }
        //Buff maximal 6 oder -6
        for (int i = 0; i < 5; i++) {
            buff[i] += anw[i];
            if (buff[i] < -6) {
                buff[i] = -6;
            } else if (buff[i] > 6) {
                buff[i] = 6;
            }
        }
    }

    public void resetBuff() {
        for (int i = 0; i < 5; i++) {
            buff[i] = 0;
        }
    }

    public void appStatus(Status status) {
        if (this.status == Status.NULL && status != Status.NULL) {
            this.status = status;
            System.out.println(name + " hat Status: " + this.status.toString());
        }
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String rundeStatus() {
        int rnd = (int) (Math.random() * 101);
        switch (status) {
            case Schlaf:
                if(rnd-statCount*10 < 30){
                    status = Status.NULL;
                    statCount = 0;
                    return this.getName() + " ist aufgewacht.";
                }
                statCount++;
                return null;
            case Vergiftet:
                this.Damage((int) (kp / 8.0));
                return this.getName() + " wird vom Gift geschadet.";
            case Brennt:
                if (rnd < 15) {
                    status = Status.NULL;
                    buff[0] += 2;
                    return this.getName() + " brennt nicht mehr.";
                }
                this.Damage((int) (kp / 16.0));
                return this.getName() + " nimmt Schaden vom Feuer.";
            case Paralysiert:
                if(rnd-statCount*5 < 25){
                    status = Status.NULL;
                    statCount = 0;
                    return this.getName() + " ist nicht mehr paralysiert.";
                }
                statCount++;
                return null;
            default:
                statCount = 0;
                return null;
        }
    }

    public void eingewechselt() {
        resetBuff();
        if (status == Status.Brennt) {
            buff[0] = -2;
        }
    }

    //Get-Funktionen
    public String getName() {
        return name;
    }

    public Type getTypP() {
        return typP;
    }

    public Type getTypS() {
        return typS;
    }

    public int getKP() {
        return kp;
    }

    //statuswerte mit anwendung der buffs
    public int getAng() {
        return (int) (ang * (buff[0] < 0 ? 2 / (buff[0] * -1 + 2) : ((2 + buff[0]) / 2)));
    }

    public int getVer() {
        return (int) (ver * (buff[1] < 0 ? 2 / (buff[1] * -1 + 2) : ((2 + buff[1]) / 2)));
    }

    public int getSpAng() {
        return (int) (spang * (buff[2] < 0 ? 2 / (buff[2] * -1 + 2) : ((2 + buff[2]) / 2)));
    }

    public int getSpVer() {
        return (int) (spver * (buff[3] < 0 ? 2 / (buff[3] * -1 + 2) : ((2 + buff[3]) / 2)));
    }

    public int getInit() {
        return (int) (init * (buff[4] < 0 ? 2 / (buff[4] * -1 + 2) : ((2 + buff[4]) / 2)));
    }

    //statuswerte ohne veränderung
    public int getRealAng() {
        return ang;
    }

    public int getRealVer() {
        return ver;
    }

    public int getRealSpAng() {
        return spang;
    }

    public int getRealSpVer() {
        return spver;
    }

    public int getRealInit() {
        return init;
    }

    public boolean getTod() {
        return tod;
    }

    public int getLeben() {
        return leben;
    }

    public Attacke[] getAttacks() {
        return attacks;
    }

    public Attacke getAttack(int num) {
        return attacks[num];
    }

    public Status getStatus() {
        return status;
    }

    public Dex getDex(){ return dex; }

    /*
    public Attacke getAt3(){
        return at3;
    }
    public Attacke getAt4(){
        return at4;
    }
    */
    public String getBild1() {
        return bild1;
    }
    public String getBild2() { return bild2; }
}
