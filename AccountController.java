package com.springrest.bankingsystem;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
public class AccountController {
    @Autowired
    AccountService service;
    @PostMapping("/accounts/")
    public Account CreateAccount(@RequestBody Account acc){
        return service.createAccount(acc);
    }
    @GetMapping("/accounts/")
    public List<Account> GetAllAccounts()
    {
        return service.getAllAccounts();
    }
    @GetMapping("/accounts/{id}")
    public Account GetAccountDetails(@PathVariable Long id){
        return service.getAccountById(id);
    }
    @PutMapping("/accounts/")
    public Account UpdateAccount(@RequestBody Account acc){
        return service.updateAccount(acc);
    }
    @DeleteMapping("/accounts/{id}")
    public void DeleteAccount(@PathVariable Long id){
        service.deleteAccount(id);
    }
    @PostMapping("/accounts/{id}/deposit")
    public Account deposit(@PathVariable Long id,
                           @RequestParam BigDecimal amount) {
        return service.deposit(id, amount);
    }
    @PostMapping("/accounts/{id}/withdraw")
    public Account withdraw(@PathVariable Long id,
                            @RequestParam BigDecimal amount) {
        return service.withdraw(id, amount);
    }
    @PostMapping("/transfer")
    public void transfer(@RequestParam Long fromId,
                         @RequestParam Long toId,
                         @RequestParam BigDecimal amount) {

        service.transfer(fromId, toId, amount);
    }
}
