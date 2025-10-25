package edu.nu.owaspapivulnlab.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import edu.nu.owaspapivulnlab.model.Account;
import edu.nu.owaspapivulnlab.model.AppUser;
import edu.nu.owaspapivulnlab.repo.AccountRepository;
import edu.nu.owaspapivulnlab.repo.AppUserRepository;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountRepository accounts;
    private final AppUserRepository users;

    public AccountController(AccountRepository accounts, AppUserRepository users) {
        this.accounts = accounts;
        this.users = users;
    }

    @GetMapping("/{id}/balance")
    public ResponseEntity<?> balance(@PathVariable(name = "id") Long id, Authentication auth) {
        // Get the current user
        AppUser user = users.findByUsername(auth.getName())
            .orElseThrow(() -> new RuntimeException("User not found"));
            
        Account account = accounts.findById(id)
            .orElseThrow(() -> new RuntimeException("Account not found"));
            
        // Check if the account belongs to the authenticated user
        if (!account.getOwnerUserId().equals(user.getId())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        
        return ResponseEntity.ok(new AccountResponseDTO(account));
    }

    @PostMapping("/{id}/transfer")
    public ResponseEntity<?> transfer(@PathVariable Long id, @RequestParam Double amount, Authentication auth) {
        // Get the current user
        AppUser user = users.findByUsername(auth.getName())
            .orElseThrow(() -> new RuntimeException("User not found"));
            
        Account account = accounts.findById(id)
            .orElseThrow(() -> new RuntimeException("Account not found"));
            
        // Check if the account belongs to the authenticated user
        if (!account.getOwnerUserId().equals(user.getId())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        
        account.setBalance(account.getBalance() - amount);
        accounts.save(account);
        return ResponseEntity.ok(new AccountResponseDTO(account));
    }

    @GetMapping("/mine")
    public List<AccountResponseDTO> mine(Authentication auth) {
        if (auth == null) {
            throw new org.springframework.security.access.AccessDeniedException("Authentication required");
        }
        AppUser me = users.findByUsername(auth.getName())
            .orElseThrow(() -> new RuntimeException("User not found"));
        return accounts.findByOwnerUserId(me.getId()).stream()
            .map(AccountResponseDTO::new)
            .collect(Collectors.toList());
    }
}
