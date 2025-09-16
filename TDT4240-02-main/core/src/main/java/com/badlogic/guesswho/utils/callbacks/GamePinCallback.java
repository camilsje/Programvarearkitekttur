package com.badlogic.guesswho.utils.callbacks;

public interface GamePinCallback {
    void onPinGenerated(String pin);
    void onError(String error);
}
