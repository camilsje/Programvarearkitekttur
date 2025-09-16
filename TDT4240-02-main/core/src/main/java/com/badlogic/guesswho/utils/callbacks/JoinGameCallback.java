package com.badlogic.guesswho.utils.callbacks;

public interface JoinGameCallback {
    void onSuccess();
    void onError(String errorMessage);
}
