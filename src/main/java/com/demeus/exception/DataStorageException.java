package com.demeus.exception;

/** Raised when the local JSON archive cannot be read or written safely. */
public class DataStorageException extends RuntimeException {
    public DataStorageException(String message, Throwable cause) { super(message, cause); }
}
