package edu.nu.owaspapivulnlab.web;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class CreateUserRequestDTO {
    @NotBlank(message = "Username is required")
    private String username;
    
    @NotBlank(message = "Password is required")
    private String password;
    
    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;

    // Only getters - make DTO immutable
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getEmail() { return email; }
}