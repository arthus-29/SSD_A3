package edu.nu.owaspapivulnlab.exception;

public class BusinessException extends ApiException {
    public BusinessException(String message) {
        super(message, "BUSINESS_ERROR");
    }
}