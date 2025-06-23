package com.example.pokemonproject.model.pokemon;

public enum Dex { Bisaflor, Glurak, Turtok, Gengar;
    public static Pokemon newPokemon(Dex dex){
        return switch (dex) {
            case Bisaflor -> new Bisaflor();
            case Glurak -> new Glurak();
            case Turtok -> new Turtok();
            case Gengar -> new Gengar();
            //...
            default -> null;
        };
    }
}
