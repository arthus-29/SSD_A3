package edu.nu.owaspapivulnlab.exception;

public class AuthenticationException extends ApiException {
    public AuthenticationException(String message) {
        super(message, "AUTHENTICATION_FAILED");
    }
}