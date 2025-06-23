package com.example.pokemonproject.view;

import com.example.pokemonproject.model.pokemon.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;

/**
 * A dialog window for selecting a Pokémon from a list.
 * Returns the selected Pokémon when confirmed.
 */
public class PokemonSelection extends Dialog<Pokemon> {

    public PokemonSelection() {
        setTitle("Choose Your Pokémon");

        // List of available Pokémon
        ListView<Pokemon> lvPokemon = new ListView<>();
        lvPokemon.getItems().addAll(
            new Bisaflor(), 
            new Glurak(), 
            new Turtok(), 
            new Gengar()
        );

        // Dialog Buttons
        ButtonType selectButton = new ButtonType("Select", ButtonBar.ButtonData.OK_DONE);
        getDialogPane().getButtonTypes().addAll(selectButton, ButtonType.CANCEL);

        // Layout
        GridPane grid = new GridPane();
        grid.add(new Label("Available Pokémon:"), 0, 0);
        grid.add(lvPokemon, 0, 1);
        getDialogPane().setContent(grid);

        // Return the selected Pokémon when "Select" is clicked
        setResultConverter(button -> 
            button == selectButton ? lvPokemon.getSelectionModel().getSelectedItem() : null
        );
    }
}