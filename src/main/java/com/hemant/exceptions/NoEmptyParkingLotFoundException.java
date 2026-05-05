package com.hemant.exceptions;

public class NoEmptyParkingLotFoundException extends Exception {
    public NoEmptyParkingLotFoundException() {
        super("No empty parking lot found");
    }
}
