package com.example.pokemonproject.model.pokemon;

public enum Dex { Bisaflor, Glurak, Turtok, Gengar, Dragoran, Relaxo, Sichlor, Guardevoir;
    public static Pokemon newPokemon(Dex dex){
        return switch (dex) {
            case Bisaflor -> new Bisaflor();
            case Glurak -> new Glurak();
            case Turtok -> new Turtok();
            case Gengar -> new Gengar();
            case Dragoran ->  new Dragoran();
            case Relaxo -> new Relaxo();
            case Sichlor -> new Sichlor();
            case Guardevoir -> new Guardevoir();
            //...
            default -> null;
        };
    }
    public static Pokemon newPokemon(int i){
        return newPokemon(Dex.values()[i]);
    }

    public int getInt(Dex dex){
        return dex.ordinal();
    }

    public Dex getDex(int i){
        return Dex.values()[i];
    }

    public static int size() {
        return Dex.values().length;
    }
}
