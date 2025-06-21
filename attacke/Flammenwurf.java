package attacke;
import pokemon.*;

//https://www.pokewiki.de/Flammenwurf
public class Flammenwurf extends Attacke{
    public Flammenwurf(){
        name = "Flammenwurf";
        beschreibung= "Diese kraftvolle FEUER-Attacke verbrennt den Gegner mit einer Wahrscheinlichkeit von 1:10.";
        typ = Type.Feuer;
        dmg = 95;
        genau = 100;
        AP = 15;
        restAP = 15;
        buffI = new int[] {0,0,0,0,0};
        buffD = new int[] {-2,0,0,0,0}; //Brennt ein Gegner, wird sein Angriff halbiert!
        buffgenau = 10;
        spz = true;
        rück = 0;
        status = Status.Brennt;
        statusgenau = 10;
        schreckgenau = 0;
    }
}
