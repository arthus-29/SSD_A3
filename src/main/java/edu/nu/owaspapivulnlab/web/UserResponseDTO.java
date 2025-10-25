package edu.nu.owaspapivulnlab.web;

import edu.nu.owaspapivulnlab.model.AppUser;
import com.fasterxml.jackson.annotation.JsonProperty;

public class UserResponseDTO {
    private Long id;
    private String username;
    private String email;
    private String role;
    @JsonProperty("isAdmin")
    private boolean admin;

    public UserResponseDTO(AppUser user) {
        this.id = user.getId();
        this.username = user.getUsername();
        this.email = user.getEmail();
        this.role = user.getRole();
        this.admin = user.isAdmin();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    @JsonProperty("isAdmin")
    public boolean getAdmin() { return admin; }
    public void setAdmin(boolean admin) { this.admin = admin; }
}