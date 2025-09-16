package com.badlogic.guesswho.controller.state.gamePlayStates;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.guesswho.FirebaseInterface;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.controller.buttonControllers.HelpButtonController;
import com.badlogic.guesswho.controller.state.gameSetupStates.GameModeState;
import com.badlogic.guesswho.controller.state.GameStateManager;
import com.badlogic.guesswho.controller.state.State;
import com.badlogic.guesswho.model.characterModels.CharacterGridModel;
import com.badlogic.guesswho.model.characterModels.CharacterModel;
import com.badlogic.guesswho.view.gamePlayViews.MultiPlayerView.Role;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.guesswho.view.gamePlayViews.MultiPlayerView;
import com.badlogic.guesswho.view.popUpViews.PopUpQuitView;

public class MultiPlayerState extends State {
    private final MultiPlayerView view;
    private Role playerRole;
    private final HelpButtonController helpController;
    private final boolean SendQuestion;
    private final PopUpQuitView quitPopup;
    private final Stage quitPopupStage;
    private final FirebaseInterface FBI = GuessWho.instance.FBI;
    private final String gamePin;
    private ChangeListener sendListener;
    private ChangeListener yesListener;
    private ChangeListener noListener;
    private ChangeListener turnDoneListener;
    private CharacterGridModel characterGridModel;

    public MultiPlayerState(GameStateManager gsm, boolean SendQuestion, String gamePin) {
        super(gsm);
        this.SendQuestion = SendQuestion;
        this.gamePin = gamePin;
        this.characterGridModel = new CharacterGridModel(true, gamePin);

        this.playerRole = SendQuestion ? Role.SENDER : Role.RECEIVER;
        this.view = new MultiPlayerView(playerRole, gamePin);

        this.helpController = new HelpButtonController(gsm);
        this.quitPopupStage = new Stage(new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT));
        this.quitPopup = new PopUpQuitView(quitPopupStage);

        // Handles the "Help" button press and switches to the LoginState.
        view.getHelpButtonView().setClickListener(() -> {
            helpController.onHelpPressed(true);
        });

        // Handles the "Quit" button press and switches to the LoginState.
        view.getQuitButtonView().setClickListener(() -> {
            quitPopup.setYesClickListener(() -> {
                GuessWho.instance.FBI.terminateGame(gamePin);
                gsm.set(new GameModeState(gsm));  // Return to menu
            });

            quitPopup.setNoClickListener(() -> {
                quitPopup.hide();
                Gdx.input.setInputProcessor(view.getStage());
            });

            quitPopup.show();
            Gdx.input.setInputProcessor(quitPopupStage);
        });

        view.getGuessButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                if (GuessWho.instance.getPlayer().equals("1")) {
                    GuessWho.instance.FBI.getChosenCharacter("2", gamePin, opponentsCharacter -> {
                        Gdx.app.postRunnable(() -> {
                            CharacterModel model = characterGridModel.getCharacterByName(opponentsCharacter);
                            System.out.println("Player2"+opponentsCharacter);
                            gsm.push(new GuessCharacterState(gsm, gamePin, model));
                        });
                    });
                } else if (GuessWho.instance.getPlayer().equals("2")) {
                    GuessWho.instance.FBI.getChosenCharacter("1", gamePin, opponentsCharacter -> {
                        Gdx.app.postRunnable(() -> {
                            CharacterModel model = characterGridModel.getCharacterByName(opponentsCharacter);
                            System.out.println("Player1"+opponentsCharacter);
                            gsm.push(new GuessCharacterState(gsm, gamePin, model));
                        });
                    });
                } else {
                    System.out.println("Something went wrong");
                }

            }
        });

        turnChangeDoneListener();


        // Listen for when the opponent correctly guesses your character
        FBI.listenForOpponentWin(gamePin, GuessWho.instance.getCurrentUser().getUsername(), (opponentName, opponentCharacter) -> {
            Gdx.app.postRunnable(() -> {
                CharacterModel model = characterGridModel.getCharacterByName(opponentCharacter);
                gsm.set(new EndGameState(gsm,false, model));
            });
        });
    }

    // Writes question to FB when pressing send
    private void addSendButtonListener() {
        sendListener = new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                FBI.createQuestion(view.getQuestionText(), gamePin);
            }
        };
        view.getSendButton().addListener(sendListener);
    }

    // Reads senders question from FB
    private void questionListener(String gamePin) {
        FBI.readQuestion(gamePin, question -> {
            view.setReceivedQuestion(question);
        });
    }

    // Listens to the turn done button
    private void addTurnDoneButtonListener() {
        turnDoneListener = new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                FBI.clearQA(gamePin);
                FBI.toggleTurnFB(gamePin);
            }
        };
        view.getTurnDoneButton().addListener(turnDoneListener);
    }

    // Checks that the turn is changed in FB and updates the UI
    private void turnChangeDoneListener() {
        FBI.listenForTurnChange(gamePin, firebaseTurn -> {

            String localPlayerId = GuessWho.instance.getPlayer(); // "1" or "2"
            String localPlayerKey = "Player" + localPlayerId;

            Role newRole = firebaseTurn.equals(localPlayerKey) ? Role.SENDER : Role.RECEIVER;

            // Update player role in the state and view
            this.playerRole = newRole;
            view.setRole(newRole);


            clearAllRoleSpecificListeners();


            Gdx.app.postRunnable(() -> {
                view.resetTextFields();
                view.setUI(() -> {
                    attachListenersForCurrentRole();
                });
            });
        });
    }

    // Reattaches button-listeners
    private void attachListenersForCurrentRole() {
        if (playerRole == Role.SENDER) {
            addSendButtonListener();
            addTurnDoneButtonListener();
            answerListener(gamePin);
        } else {
            addYesButtonListener();
            addNoButtonListener();
            questionListener(gamePin);
        }
    }

    // Clears all button listeners
    private void clearAllRoleSpecificListeners() {
        if (sendListener != null) {
            view.getSendButton().removeListener(sendListener);
            sendListener = null;
        }
        if (turnDoneListener != null) {
            view.getTurnDoneButton().removeListener(turnDoneListener);
            turnDoneListener = null;
        }
        if (yesListener != null) {
            view.getYesButton().removeListener(yesListener);
            yesListener = null;
        }
        if (noListener != null) {
            view.getNoButton().removeListener(noListener);
            noListener = null;
        }
    }

    // Writes answer "yes" to FB when the yes button is pressed
    private void addYesButtonListener() {
        yesListener = new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                FBI.createAnswer("", gamePin);
                FBI.createAnswer("Yes", gamePin);
            }
        };
        view.getYesButton().addListener(yesListener);
    }

    // Writes answer "no" to FB when the no button is pressed
    private void addNoButtonListener() {
        noListener = new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                FBI.createAnswer("", gamePin);
                FBI.createAnswer("No", gamePin);
            }
        };
        view.getNoButton().addListener(noListener);
    }

    // Reads answers from FB
    private void answerListener(String gamePin) {
        FBI.readAnswer(gamePin, answer -> {
            if (answer == null || answer.trim().isEmpty()) return;
            view.setReceivedAnswer(answer);
        });
    }

    @Override
    protected void handleInput() {

    }

    @Override
    public void update(float dt) {

    }

    @Override
    public void render(SpriteBatch sb) {
        view.render();
        quitPopup.render();
    }

    @Override
    public void dispose() {
        clearAllRoleSpecificListeners();
        view.dispose();
        quitPopup.dispose();
    }

    @Override
    public void resume() {
        Gdx.input.setInputProcessor(view.getStage());
        attachListenersForCurrentRole();
    }
}
