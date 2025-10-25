package edu.nu.owaspapivulnlab.web;

import edu.nu.owaspapivulnlab.model.Account;

public class AccountResponseDTO {
    private Long id;
    private String iban;
    private Double balance;

    public AccountResponseDTO(Account account) {
        this.id = account.getId();
        this.iban = account.getIban();
        this.balance = account.getBalance();
    }

    public Long getId() { return id; }
    public String getIban() { return iban; }
    public Double getBalance() { return balance; }
}