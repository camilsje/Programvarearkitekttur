package com.badlogic.guesswho.view.buttonViews;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.guesswho.GuessWho;

public class HelpButtonView {

    private final Texture helpCircle;

    private final Rectangle bounds;

    private ClickListener listener;

    public interface ClickListener {
        void onClick();
    }

    public HelpButtonView() {
        helpCircle = new Texture("Buttons/HelpCircle.png");
        float size = 95f; // Standard size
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
        sb.draw(helpCircle, bounds.x, bounds.y, bounds.width, bounds.height);

        if (Gdx.input.justTouched()) {
            float x = Gdx.input.getX();
            float y = Gdx.graphics.getHeight() - Gdx.input.getY();
            if (bounds.contains(x, y) && listener != null) {
                listener.onClick();
            }
        }
    }

    public void dispose() {
        helpCircle.dispose();
    }
}


