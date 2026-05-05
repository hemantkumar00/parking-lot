package com.hemant.exceptions;

public class GateNotFoundException extends Exception {
    public GateNotFoundException() {
        super("Gate not found");
    }
}
