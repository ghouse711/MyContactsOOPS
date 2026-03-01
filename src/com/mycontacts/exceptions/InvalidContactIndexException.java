package com.mycontacts.exceptions;


public class InvalidContactIndexException extends Exception {
    public InvalidContactIndexException(int idx) {
        super("Invalid contact index: " + (idx + 1)); // +1 to show user-facing numbering
    }
}

