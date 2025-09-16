package com.badlogic.guesswho.model.characterModels;

import com.badlogic.guesswho.view.characterViews.CharacterCard;

import java.util.ArrayList;
import java.util.List;

public class CharacterGridModel {
    private List<CharacterModel> allCharacters;
    private boolean isMultiplayer;


    /**
     * Constructor for CharacterBoardModel
     * @param isMultiplayer True if the game is multiplayer, false otherwise
     */
    public CharacterGridModel(boolean isMultiplayer) {
        this.isMultiplayer = isMultiplayer;
        this.allCharacters = new ArrayList<>();
        loadCharacters();
    }
    public CharacterGridModel(boolean isMultiplayer, String gamePin) {
        this.isMultiplayer = isMultiplayer;
        this.allCharacters = new ArrayList<>();

        loadCharacters();
    }

    /**
     * Load all characters from the assets folder and add them to the list
     */
    public void loadCharacters() {
        allCharacters.add(new CharacterModel("Andre", "Characters/Andre.png"));
        allCharacters.add(new CharacterModel("Chloe", "Characters/Chloe.png"));
        allCharacters.add(new CharacterModel("Dante", "Characters/Dante.png"));
        allCharacters.add(new CharacterModel("Dwight", "Characters/Dwight.png"));
        allCharacters.add(new CharacterModel("Iris", "Characters/Iris.png"));
        allCharacters.add(new CharacterModel("James", "Characters/James.png"));
        allCharacters.add(new CharacterModel("Kim", "Characters/Kim.png"));
        allCharacters.add(new CharacterModel("Kris", "Characters/Kris.png"));
        allCharacters.add(new CharacterModel("Mark", "Characters/Mark.png"));
        allCharacters.add(new CharacterModel("Nick", "Characters/Nick.png"));
        allCharacters.add(new CharacterModel("Nora", "Characters/Nora.png"));
        allCharacters.add(new CharacterModel("Philip", "Characters/Philip.png"));
        allCharacters.add(new CharacterModel("Samar", "Characters/Samar.png"));
        allCharacters.add(new CharacterModel("Sara", "Characters/Sara.png"));
        allCharacters.add(new CharacterModel("Stacy", "Characters/Stacy.png"));
        allCharacters.add(new CharacterModel("Victoria", "Characters/Victoria.png"));
    }


    /**
     * Get all characters from the list
     * @return List of all characters
     */
    public List<CharacterModel> getAllCharacters() {
        return allCharacters;
    }

    /**
     * Get a character by name
     * @param name Name of the character
     * @return Character with the given name
     */
    public CharacterModel getCharacterByName(String name) {
        for (CharacterModel c : getAllCharacters()) {
            if (c.getName().equalsIgnoreCase(name)) {
                return c;
            }
        }
        return null;
    }
}
