package com.engfelipelacerda.sophia.exceptions;

public class NewPasswordMustBeDifferentException extends RuntimeException {
    public NewPasswordMustBeDifferentException() {
        super("New password is the same as the old password.");
    }
}
