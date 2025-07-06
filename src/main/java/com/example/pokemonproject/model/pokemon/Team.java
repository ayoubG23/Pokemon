package com.example.pokemonproject.model.pokemon;
import com.example.pokemonproject.model.attacke.Attacke;

public class Team {
    Pokemon[] pokemons;
    Pokemon aktuell;
    boolean tod;

    public Team(){
        pokemons = new Pokemon[4];
        aktuell = null;
        tod = false;
        for(int i = 0; i < 4; i++){
            pokemons[i] = null;
        }
    }
    public Team(Pokemon[] pokemons){
        this.pokemons = pokemons;
        aktuell = pokemons[0];
        tod = false;
    }
    public boolean addPokemon(Dex d){
        if(hasPokemon(d)){return false;}
        for(int i = 0; i < 4; i++){
            if(pokemons[i] == null){
                pokemons[i] = Dex.newPokemon(d);
                return true;
            }
        }
        return false;
    }

    public boolean hasPokemon(Dex d){
        for(int i = 0; i < 4; i++){
            if(pokemons[i] != null && pokemons[i].getDex()==d){
                return true;
            }
        }
        return false;
    }
    public Pokemon getPokemon(Dex dex){
        for(int i = 0; i < 4; i++){
            if(pokemons[i] != null && pokemons[i].getDex()==dex){
                return pokemons[i];
            }
        }
        return null;
    }

    public boolean removePokemon(Dex d){
        for(int i = 0; i < 4; i++){
            if(pokemons[i] != null && pokemons[i].getDex()==d){
                pokemons[i] = null;
                for(int j = i; j < 3; j++){
                    pokemons[j] = pokemons[j+1];
                }
                return true;
            }
        }
        return false;
    }

    public boolean checkTod(){
        for(int i = 0; i < 4; i++){
            if(pokemons[i] != null){
                if(!pokemons[i].getTod()){
                    tod = false;
                    return false;
                }
            }
        }
        tod = true;
        return true;
    }

    public int size(){
        return 4;
    }

    public Pokemon[] getPokemons(){
        return pokemons;
    }
    public void setPokemons(Pokemon[] pokemons){
        this.pokemons = pokemons;
    }
    public Pokemon getAktuell(){
        return aktuell;
    }
    public boolean setAktuell(Dex dex){
        for(int i = 0; i < 4; i++){
            if(pokemons[i] != null && pokemons[i].getDex()==dex){
                aktuell = pokemons[i];
                return true;
            }
        }
        return false;
    }
    public Dex[] getDexs(){ return new Dex[]{pokemons[0].getDex(), pokemons[1].getDex(), pokemons[2].getDex(), pokemons[3].getDex()}; }
    public boolean isTod(){
        return tod;
    }
}
