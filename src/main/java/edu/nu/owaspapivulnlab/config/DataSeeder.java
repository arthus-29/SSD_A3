package edu.nu.owaspapivulnlab.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import edu.nu.owaspapivulnlab.model.Account;
import edu.nu.owaspapivulnlab.model.AppUser;
import edu.nu.owaspapivulnlab.repo.AccountRepository;
import edu.nu.owaspapivulnlab.repo.AppUserRepository;

@Configuration
public class DataSeeder {
    @Bean
    CommandLineRunner seed(AppUserRepository users, AccountRepository accounts, PasswordEncoder passwordEncoder) {
        return args -> {
            if (users.count() == 0) {
                AppUser u1 = users.save(AppUser.create(
                    "alice",
                    passwordEncoder.encode("alice123"),
                    "alice@cydea.tech",
                    "USER",
                    false
                ));
                
                AppUser u2 = users.save(AppUser.create(
                    "bob",
                    passwordEncoder.encode("bob123"),
                    "bob@cydea.tech",
                    "ADMIN",
                    true
                ));
                
                Account a1 = new Account();
                a1.setOwnerUserId(u1.getId());
                a1.setIban("PK00-ALICE");
                a1.setBalance(1000.0);
                accounts.save(a1);
                    
                Account a2 = new Account();
                a2.setOwnerUserId(u2.getId());
                a2.setIban("PK00-BOB");
                a2.setBalance(5000.0);
                accounts.save(a2);
            }
        };
    }
}
