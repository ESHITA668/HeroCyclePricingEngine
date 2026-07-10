package com.herocycle.pricingengine.exception;

public class PartNotFoundException extends RuntimeException {

    public PartNotFoundException(String message) {
        super(message);
    }
}