package com.sixian.inkflow.exception;

/**
 * Thrown when a media lookup operation finds no matching item.
 * This is a checked exception — callers are forced to handle the missing-item case.
 */
public class MediaNotFoundException extends Exception {

    public MediaNotFoundException(String message) {
        super(message);
    }
}