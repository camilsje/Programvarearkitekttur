package com.badlogic.guesswho.lwjgl3;

import com.badlogic.guesswho.FirebaseInterface;
import com.badlogic.guesswho.model.characterModels.CharacterModel;
import com.badlogic.guesswho.model.questionModels.QuestionsModel;

import java.util.List;
import java.util.function.Consumer;
import com.badlogic.guesswho.utils.callbacks.FirebaseUserCallback;
import com.badlogic.guesswho.utils.callbacks.GamePinCallback;
import com.badlogic.guesswho.utils.callbacks.JoinGameCallback;

public class DesktopFB implements FirebaseInterface {

    @Override
    public void getRandomCharacter(Consumer<CharacterModel> callback) {
    }

    @Override
    public void getQuestions(Consumer<List<QuestionsModel>> callback) {

    }

    @Override
    public void readOrWriteUser(String username, FirebaseUserCallback firebaseUserCallback) {
    }
    @Override
    public void generateUniqueGamePin(GamePinCallback callback) {
    }

    @Override
    public void createGameSession(String gamePin, String username) {

    }

    @Override
    public void joinGameSession(String gamePin, String username, JoinGameCallback joinGameCallback) {
    }

    @Override
    public void saveSelectedCharacter(String gamePin, String username, String characterName) {

    }

    @Override
    public void createQuestion(String question) {

    }

    @Override
    public void readQuestion() {

    }
//    @Override
//    public void SetOnValueBasedListener() {
//
//    }
//
//    @Override
//    public void SetValueInDB(String target, String value) {
//
//    }
}
