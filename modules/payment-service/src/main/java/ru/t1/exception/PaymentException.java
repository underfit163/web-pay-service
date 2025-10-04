package ru.t1.exception;

public class PaymentException extends RuntimeException {

    public PaymentException(String message) {
        super(message);
    }

}