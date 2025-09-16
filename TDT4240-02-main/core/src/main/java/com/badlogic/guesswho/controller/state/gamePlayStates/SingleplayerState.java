package com.badlogic.guesswho.controller.state.gamePlayStates;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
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
import com.badlogic.guesswho.model.characterModels.CharacterModel;
import com.badlogic.guesswho.model.questionModels.QuestionsManager;
import com.badlogic.guesswho.model.questionModels.QuestionsModel;
import com.badlogic.guesswho.view.popUpViews.PopUpQuitView;
import com.badlogic.guesswho.view.popUpViews.PopUpView;
import com.badlogic.guesswho.view.gamePlayViews.SingleplayerView;


public class SingleplayerState extends State {

    private final SingleplayerView view;

    private final HelpButtonController helpController;
    private final PopUpQuitView quitPopup;
    private final Stage previousInput;

    private final Stage quitPopupStage;

    private final FirebaseInterface FBI;

    private String selectedQuestion = null;
    private CharacterModel characterToGuess;

    private QuestionsManager questionsManager;


    public SingleplayerState(GameStateManager gsm) {
        super(gsm);
        this.quitPopupStage = new Stage(new FitViewport(GuessWho.WIDTH, GuessWho.HEIGHT));
        this.view = new SingleplayerView();
        this.previousInput = view.getStage();
        this.helpController = new HelpButtonController(gsm);
        this.questionsManager = new QuestionsManager();
        FBI = GuessWho.instance.FBI;
        PopUpView popUpView = new PopUpView();
        this.quitPopup = new PopUpQuitView(quitPopupStage);

        // Handles the "Help" button press and switches to the LoginState.
        view.getHelpButtonView().setClickListener(() -> {
            helpController.onHelpPressed(true);
        });

        // Handles the "Quit" button press and switches to the LoginState.
        view.getQuitButtonView().setClickListener(() -> {
            quitPopup.setYesClickListener(() -> gsm.push(new GameModeState(gsm))); //DOBBELTSJEKK
            quitPopup.setNoClickListener(() -> {
                quitPopup.hide();
                Gdx.input.setInputProcessor(previousInput); // ✅ Return control to the game stage
            });
            quitPopup.show();
            Gdx.input.setInputProcessor(quitPopupStage);
        });

        // Set up the listener for the "Send" button click.
        view.getGuessButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                gsm.push(new GuessCharacterState(gsm, null, characterToGuess));
            }
        });
        setRandomCharacter();
        answerQuestion();

    }

    /**
     * Sets up the character to guess for this session by fetching a random character
     */
    private void setRandomCharacter() {
        FBI.getRandomCharacter((character) -> {
            if (character != null) {
                characterToGuess = character;
                System.out.println("Character to guess: " + characterToGuess.getName());
            } else {
                System.err.println("Failed to load character to guess.");
            }
        });

        FBI.getQuestions(questions -> {
            questionsManager.setQuestions(questions);
            view.setQuestions(questionsManager.getAll());
        });
    }



    /**
     * Set up the listener for the "Send" button click. When the button is clicked,
     * the selected question is retrieved from the view. If a question is selected,
     * and a character to guess is available, the question is matched against the
     * character's questions. The result is displayed in a popup.
     * Remove the matched question from the list of questions.
     */
    private void answerQuestion() {
        view.getSendButton().addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                selectedQuestion = view.getSelectedQuestion();

                if (selectedQuestion != null && characterToGuess != null) {
                    QuestionsModel matched = questionsManager.findByText(selectedQuestion);

                    if (matched != null) {
                        boolean result = characterToGuess.questionMatch(matched);
                        String message = result ? "Yes" : "No";
                        view.getPopupView().showPopup(message, result, 2);

                        questionsManager.remove(matched);

                        view.setQuestions(questionsManager.getAll());
                    }
                }
            }
        });
    }

    @Override
    protected void handleInput() {
    }

    @Override
    public void update(float dt) {
        handleInput();
    }

    @Override
    public void render(SpriteBatch sb) {
        view.render();
        quitPopup.render();
    }

    @Override
    public void dispose() {
        view.dispose();
        quitPopup.dispose();
    }

    @Override
    public void resume() {
        Gdx.input.setInputProcessor(view.getStage());
    }
}
