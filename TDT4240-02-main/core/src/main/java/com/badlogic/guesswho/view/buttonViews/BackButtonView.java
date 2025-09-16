package com.badlogic.guesswho.view.buttonViews;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.guesswho.GuessWho;

public class BackButtonView {
    private final Texture backButton;

    private final Rectangle bounds;


    /**
     * Interface for the click listener.
     */
    public interface ClickListener {
        void onClick();
    }
    private ClickListener listener;

    public BackButtonView() {
        backButton= new Texture("Buttons/BackButton.png");
        float size = 92f; // Standard size
        float buttonX = GuessWho.WIDTH - 1050;
        float buttonY = GuessWho.HEIGHT - size - 20;

        bounds = new Rectangle(buttonX, buttonY, size, size);
    }

    /**
     * Sets the click listener for the help button.
     * @param listener This listener will be triggered when the user taps inside the button's bounds.
     */
    public void setClickListener(ClickListener listener) {
        this.listener = listener;
    }

    /**
     * Renders the help button and checks if it was clicked.
     * @param sb  The SpriteBatch used for rendering.
     */
    public void render(SpriteBatch sb) {
        sb.draw(backButton, bounds.x, bounds.y, bounds.width, bounds.height);

        if (Gdx.input.justTouched()) {
            float x = Gdx.input.getX();
            float y = Gdx.graphics.getHeight() - Gdx.input.getY();
            if (bounds.contains(x, y) && listener != null) {
                listener.onClick();
            }
        }
    }

    public void dispose() {
        backButton.dispose();
    }


}
