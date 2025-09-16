package com.badlogic.guesswho.utils.callbacks;

import com.badlogic.guesswho.model.userModels.UserModel;

/**
 * Callback interface for Firebase user operations
 */

public interface FirebaseUserCallback {
    void onUserLoaded(UserModel user);
    void onUserCreated(UserModel user);
    void onError(Exception e);
}
