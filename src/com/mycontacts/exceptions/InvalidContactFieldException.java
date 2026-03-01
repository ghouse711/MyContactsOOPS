package com.mycontacts.exceptions;


public class InvalidContactFieldException extends Exception {
    public InvalidContactFieldException(int field) {
        super("Invalid field selection: " + (field + 1) + ". Allowed: 1=Name, 2=Phone, 3=Email");
    }
}
