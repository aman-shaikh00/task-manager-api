package com.aman.taskmanager.exception;

public class ValidationException extends TaskManagerException {
    private final String field;

    public ValidationException(String field, String reason) {
        super(String.format("Validation failed for %s: %s", field, reason));
        this.field = field;
    }

    public String getField() { return field; }
}
