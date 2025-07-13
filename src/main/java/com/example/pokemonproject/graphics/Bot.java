package com.example.pokemonproject.graphics;
import com.example.pokemonproject.model.attacke.Attacke;
import com.example.pokemonproject.model.pokemon.Dex;
import com.example.pokemonproject.model.pokemon.Team;

import com.example.pokemonproject.model.pokemon.Pokemon;
import com.example.pokemonproject.model.pokemon.Type;


public class Bot {
    Team team;
    double[][][] calc; //IDEE: []BOT-POKEMON, []GEGNER-POKEMON, []ATTACKEN-GEGNER UND BOT
    Dex[] ordnung; //FÜR calc um zu wissen welcher index welche Pokemom
    public Bot(Team team, Team geg){
        this.team = team;
        calc = new double[4][4][14];
        ordnung = new Dex[] {geg.getPokemons()[0].getDex(), geg.getPokemons()[1].getDex(), geg.getPokemons()[2].getDex(),  geg.getPokemons()[3].getDex()};
        //pokemon bewertung errechnen
        for(int a = 0; a < 4; a++){
            for(int b = 0; b < 4; b++){
                for(int c = 0; c < 4; c++){
                    calc[a][b][c] = Type.angriff(team.getPokemons()[a].getAttacks()[c].getTyp(), geg.getPokemons()[b].getTypP())*Type.angriff(team.getPokemons()[a].getAttacks()[c].getTyp(), geg.getPokemons()[b].getTypS());
                    calc[a][b][c+4] = team.getPokemons()[a].getAttacks()[c].getDamage();
                    calc[a][b][c+8] = Type.angriff(geg.getPokemons()[b].getAttacks()[c].getTyp(), team.getPokemons()[a].getTypP())*Type.angriff(geg.getPokemons()[b].getAttacks()[c].getTyp(), team.getPokemons()[a].getTypS());
                }
                calc[a][b][12] = calc[a][b][0]+calc[a][b][1]+calc[a][b][2]+calc[a][b][3]; // stärke bot
                calc[a][b][13] = calc[a][b][8]+calc[a][b][9]+calc[a][b][10]+calc[a][b][11]; // stärke gegner
            }
        }
    }

    public Zug aiTurn(Pokemon geg){
        int indexDex = 0;
        double calcD;
        double calcMax;
        int calcMaxIndex;
        //setup zu berechnung
        for(int i = 0; i<4; i++){
            if(geg.getDex() == ordnung[i]){
                indexDex = i;
            }
        }
        int botDex = 0;
        for(int i = 0; i<4; i++){
            if(team.getAktuell().getDex() == team.getPokemons()[i].getDex()){
                botDex = i;
            }
        }
        // gucken ob wechseln gut ist, beste ausgerechnete angriffstärke differenz hat und ob mehr als 40 prozent kp
        if(calc[botDex][indexDex][12]<calc[botDex][indexDex][13]) {
            calcMax = calc[botDex][indexDex][12]-calc[botDex][indexDex][13];
            calcMaxIndex = botDex;
            for (int j = 0; j < 4; j++) {
                calcD = calc[j][indexDex][12]-calc[j][indexDex][13];
                if (calcD > calcMax) {
                    calcMax = calcD;
                    calcMaxIndex = j;
                }
            }
            if(calcMaxIndex != botDex && (double)team.getPokemons()[calcMaxIndex].getLeben()/team.getPokemons()[calcMaxIndex].getKP() > 0.4){
                return new Zug(null, team.getPokemons()[calcMaxIndex].getDex(), true);
            }
        }
        int rnd = (int)(Math.random()*101);
        if(rnd<60){
            //starke Attacke brechnen
            calcD = 0;
            calcMax = 0;
            calcMaxIndex = -1;
            for(int i = 0; i<4; i++){
                calcD  =calc[botDex][indexDex][i]*calc[botDex][indexDex][i+4];
                if(calcD > calcMax){
                    calcMaxIndex = i;
                    calcMax = calcD;
                }
            }
            if(calcMaxIndex != -1 && team.getAktuell().getAttacks()[calcMaxIndex].getRestAP() >0){
                return new Zug(team.getAktuell().getAttacks()[calcMaxIndex], team.getAktuell().getDex(),false );
            }
        }
        //random attacke
        while(true){
            rnd = (int) (Math.random()*4);
            if(team.getAktuell().getAttacks()[rnd].getRestAP() >0){
                return new Zug(team.getAktuell().getAttacks()[rnd], team.getAktuell().getDex(), false);
            }
        }
    }
    public Pokemon wechsel(Pokemon geg){
        int indexDex = 0;
        double calcD;
        double calcMax;
        int calcMaxIndex;for(int i = 0; i<4; i++){
            if(geg.getDex() == ordnung[i]){
                indexDex = i;
            }
        }
        int botDex = 0;
        for(int i = 0; i<4; i++){
            if(team.getAktuell().getDex() == team.getPokemons()[i].getDex()){
                botDex = i;
            }
        }
        //nimm bestes pokemon und guck ob mehr als 30 prozent kp
        calcMax = calc[botDex][indexDex][12]-calc[botDex][indexDex][13];
        calcMaxIndex = botDex;
        for (int j = 0; j < 4; j++) {
            calcD = calc[j][indexDex][12]-calc[j][indexDex][13];
            if (calcD > calcMax) {
                calcMax = calcD;
                calcMaxIndex = j;
            }
        }
        if(calcMaxIndex != botDex && (double)team.getPokemons()[calcMaxIndex].getLeben()/team.getPokemons()[calcMaxIndex].getKP() > 0.3){
            return team.getPokemons()[calcMaxIndex];
            //ansonsten nimmste das mit den meisten leben
        }else{
            calcMax = 0;
            calcMaxIndex = 0;
            for (int j = 0; j < 4; j++) {
                calcD = team.getPokemons()[j].getLeben();
                if (calcD > calcMax) {
                    calcMax = calcD;
                    calcMaxIndex = j;
                }
            }
            return team.getPokemons()[calcMaxIndex];
        }
    }
    public int getIntOrd(Dex dex){
        for(int i = 0; i<4; i++){
            if(dex == ordnung[i]){
                return i;
            }
        }
        return -1;
    }
    public static class Zug {
        Attacke at;
        Dex dex;
        boolean wecksel;
        public Zug(Attacke at, Dex dex, boolean wecksel) {
            this.at = at;
            this.dex = dex;
            this.wecksel = wecksel;
        }
        public Attacke getAt() {
            return at;
        }
        public Dex getDex() {
            return dex;
        }
        public boolean isWecksel() {
            return wecksel;
        }
    }

}

