package com.badlogic.guesswho.controller.state;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import java.util.Stack;

public class GameStateManager {
    private Stack<State> states;

    public GameStateManager() {
        states = new Stack<State>();
    }

    /**
     * Pushes a new state onto the stack.
     * @param state The state to be pushed.
     */
    public void push(State state){
        states.push(state);
    }

    /**
     * Pops the current state and resumes the previous one.
     */
    public void pop() {
        states.pop();
        if (!states.isEmpty()) {
            states.peek().resume();
        }
    }

    /**
     * Sets the current state and disposes the previous one.
     * @param state The new state to be set.
     */
    public void set(State state){
        if (!states.isEmpty()) {
            states.pop().dispose();
        }
        states.push(state);
    }

    public void update(float dt){
        if (!states.isEmpty()) {
            states.peek().update(dt);
        }
    }

    public void render(SpriteBatch sb){
        if (!states.isEmpty()) {
            states.peek().render(sb);
        }
    }

}
