package com.racing.input;

import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

import java.util.HashSet;
import java.util.Set;

// Member 3 - Commit 1: add InputHandler to track pressed keys
/**
 * Remembers every key that is held down right now.
 * Because it keeps ALL pressed keys in a set, both players can press
 * their keys at the same time and every key is handled.
 */
public class InputHandler {

    private final Set<KeyCode> pressedKeys = new HashSet<>();

    public void attach(Scene scene) {
        scene.addEventHandler(KeyEvent.KEY_PRESSED, e -> pressedKeys.add(e.getCode()));
        scene.addEventHandler(KeyEvent.KEY_RELEASED, e -> pressedKeys.remove(e.getCode()));

        // if the window loses focus while a key is held, the key-up never arrives:
        // forget all keys so no vehicle keeps driving by itself
        if (scene.getWindow() != null) {
            scene.getWindow().focusedProperty().addListener((obs, wasFocused, focused) -> {
                if (!focused) {
                    pressedKeys.clear();
                }
            });
        }
    }

    public boolean isPressed(KeyCode key) {
        return pressedKeys.contains(key);
    }

    public void clear() {
        pressedKeys.clear();
    }
}
