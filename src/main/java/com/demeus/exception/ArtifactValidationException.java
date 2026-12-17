package com.demeus.exception;

/** Raised when an artifact cannot be accepted because its data is invalid. */
public class ArtifactValidationException extends IllegalArgumentException {
    public ArtifactValidationException(String message) { super(message); }
}
