package com.badlogic.guesswho.controller.state.gamePlayStates;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.controller.buttonControllers.HelpButtonController;
import com.badlogic.guesswho.controller.buttonControllers.LeaderboardButtonController;
import com.badlogic.guesswho.controller.state.gameSetupStates.GameModeState;
import com.badlogic.guesswho.controller.state.GameStateManager;
import com.badlogic.guesswho.controller.state.State;
import com.badlogic.guesswho.model.characterModels.CharacterGridModel;
import com.badlogic.guesswho.model.characterModels.CharacterModel;
import com.badlogic.guesswho.view.characterViews.CharacterBoardGrid;
import com.badlogic.guesswho.view.gamePlayViews.EndGameView;

import java.util.ArrayList;


public class EndGameState extends State {
        private final EndGameView endGameView;
        private final LeaderboardButtonController leaderboardButtonController;
        private final HelpButtonController helpButtonController;
        private CharacterGridModel characterGridModel;
        private CharacterBoardGrid characterBoardGrid;


        public EndGameState(GameStateManager gsm, boolean isWinner, CharacterModel character) {
            super(gsm);
            this.endGameView = new EndGameView(isWinner);
            this.leaderboardButtonController = new LeaderboardButtonController(gsm);
            this.helpButtonController = new HelpButtonController(gsm);

            // Increment score for the winner
            if (isWinner && GuessWho.instance.getCurrentUser() != null) {
                GuessWho.instance.getCurrentUser().incrementScore(GuessWho.instance.getCurrentUser().getUsername());
            }

            // Handles when the leaderbutton and helpbutton is pressed
            endGameView.getHelpButtonView().setClickListener(() -> helpButtonController.onHelpPressed(true));
            endGameView.getLeaderboardButtonView().setClickListener(() -> leaderboardButtonController.onLeaderboardPressed());

            // Handles when the new game button is pressed
            endGameView.getNewGameButton().addListener(new ChangeListener() {
                @Override
                public void changed(ChangeEvent event, Actor actor) {
                    gsm.set(new GameModeState(gsm));
                }
            });

            // Handles when the leaderboard button is pressed
            endGameView.getLeaderboardButton().addListener(new ChangeListener() {
                @Override
                public void changed(ChangeEvent event, Actor actor) {
                    leaderboardButtonController.onLeaderboardPressed();
                }
            });

            // Loads all characters and sets the winning character card
            if (character != null && character.getName() != null) {
                characterGridModel = new CharacterGridModel(false);
                CharacterModel fullCharacter = characterGridModel.getCharacterByName(character.getName());

                if (fullCharacter != null) {
                    characterBoardGrid = new CharacterBoardGrid(new ArrayList<>(), false);
                    characterBoardGrid.setWinningCharacterCard(fullCharacter);
                }
            }

            Gdx.input.setInputProcessor(endGameView.getStage());
        }

        @Override
        public void handleInput() {
            if (Gdx.input.justTouched()) {
                Vector3 touchPos = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
                camera.unproject(touchPos);
            }
        }

        @Override
        public void update(float dt) {
            handleInput();
            endGameView.update(dt);
        }

        @Override
        public void render(SpriteBatch sb) {
            endGameView.render();
            characterBoardGrid.render(sb, new ShapeRenderer(),true);
        }

        @Override
        public void dispose() {
            endGameView.dispose();
        }

        @Override
        public void resume() {
            Gdx.input.setInputProcessor(endGameView.getStage());
        }
}
