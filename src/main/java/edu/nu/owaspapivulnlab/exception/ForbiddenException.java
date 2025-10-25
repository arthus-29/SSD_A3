package edu.nu.owaspapivulnlab.exception;

public class ForbiddenException extends ApiException {
    public ForbiddenException(String message) {
        super(message, "ACCESS_DENIED");
    }
}