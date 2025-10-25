package edu.nu.owaspapivulnlab.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import edu.nu.owaspapivulnlab.model.Account;
import edu.nu.owaspapivulnlab.model.AppUser;
import edu.nu.owaspapivulnlab.repo.AccountRepository;
import edu.nu.owaspapivulnlab.repo.AppUserRepository;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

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
        
        return ResponseEntity.ok(Collections.singletonMap("balance", account.getBalance()));
    }

    // VULNERABILITY(API4: Unrestricted Resource Consumption) - no rate limiting on transfer
    // VULNERABILITY(API5/1): no authorization check on owner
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
        Map<String, Object> response = new HashMap<>();
        response.put("status", "ok");
        response.put("remaining", account.getBalance());
        return ResponseEntity.ok(response);
    }

    // Safe-ish helper to view my accounts (still leaks more than needed)
    @GetMapping("/mine")
    public Object mine(Authentication auth) {
        AppUser me = users.findByUsername(auth != null ? auth.getName() : "anonymous").orElse(null);
        return me == null ? Collections.emptyList() : accounts.findByOwnerUserId(me.getId());
    }
}
