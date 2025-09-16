package com.badlogic.guesswho.view.popUpViews;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.Timer;
import com.badlogic.guesswho.GuessWho;
import com.badlogic.guesswho.utils.ui.FontUtils;

public class PopUpView {

    private final Table container;
    private Image popupImage;
    private Label messageLabel;
    private Label.LabelStyle redStyle;
    private Label.LabelStyle greenStyle;


    /**
     * Create a new PopUpView
     */
    public PopUpView() {
        popUpElement();
        container = createContainer();

    }

    /**
     * Create the popup element
     * Style and position image with color, font and size
     */
    private void popUpElement() {
        Texture popupTexture = new Texture(Gdx.files.internal("GameFeatures/PopUP.png"));
        popupImage = new Image(popupTexture);

        float popupWidth = GuessWho.WIDTH * 0.85f;
        float popupHeight = popupWidth * (popupTexture.getHeight() / (float) popupTexture.getWidth());
        popupImage.setSize(popupWidth, popupHeight);
        popupImage.setPosition((GuessWho.WIDTH - popupWidth) / 2f, (GuessWho.HEIGHT - popupHeight) / 2f);
        popupImage.setVisible(false);

        // Define colors
        Color red = new Color(0.4f, 0.0588f, 0.0627f, 1f);
        Color green = new Color(0.0235f, 0.4902f, 0.1922f, 1f);

        // Create fonts and styles and assign to fields
        BitmapFont redFont = FontUtils.createFont("fonts/Quicksand-Bold.ttf", 64, red);
        BitmapFont greenFont = FontUtils.createFont("fonts/Quicksand-Bold.ttf", 64, green);
        redStyle = new Label.LabelStyle(redFont, red);
        greenStyle = new Label.LabelStyle(greenFont, green);

        // Also create the message label using redStyle as default
        messageLabel = new Label("", redStyle);
    }


    /**
     * Create a container for the popup message
     * @return Table container
     */
    private Table createContainer() {
        Table table = new Table();
        table.setFillParent(false);
        table.setSize(popupImage.getWidth(), popupImage.getHeight());
        table.setPosition(popupImage.getX(), popupImage.getY());
        table.add(messageLabel).center();
        table.setVisible(false);
        return table;
    }


    /**
     * Add this view to a stage
     * @param stage Stage to add this view to
     */
    public void addToStage(Stage stage) {
        stage.addActor(popupImage);
        stage.addActor(container);
    }

    /**
     * Display a popup message with a Yes or No
     * @param message Message to display in the popup (Yes/No)
     * @param isYes Whether the message is a Yes or No (True or false)
     */
    public void showPopup(String message, boolean isYes, float delay) {
        messageLabel.setStyle(isYes ? greenStyle : redStyle);
        messageLabel.setText(message);

        popupImage.setVisible(true);
        container.setVisible(true);

        Timer.schedule(new Timer.Task() {
            @Override
            public void run() {
                popupImage.setVisible(false);
                container.setVisible(false);
            }
        }, delay);
    }
}

