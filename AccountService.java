package com.springrest.bankingsystem;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
    @Service
    public class AccountService {

        @Autowired
        private AccountRepository repo;

        public Account createAccount(Account acc) {
            return repo.save(acc);
        }

        public List<Account> getAllAccounts() {
            return repo.findAll();
        }

        public Account getAccountById(Long id) {
            return repo.findById(id)
                    .orElseThrow(() -> new RuntimeException("Account not found"));
        }
        public Account updateAccount(Account acc) {
            return repo.save(acc);
        }

        public void deleteAccount(Long id) {
            repo.deleteById(id);
        }
        @Transactional
        public Account deposit(Long id, BigDecimal amount) {

            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                throw new RuntimeException("Amount must be positive");
            }
            Account account = getAccountById(id);
            account.setBalance(account.getBalance().add(amount));
            return repo.save(account);
        }
        @Transactional
        public Account withdraw(Long id, BigDecimal amount) {

            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                throw new RuntimeException("Amount must be positive");
            }

            Account account = getAccountById(id);

            if (account.getBalance().compareTo(amount) < 0) {
                throw new RuntimeException("Insufficient balance");
            }

            account.setBalance(account.getBalance().subtract(amount));

            return repo.save(account);
        }
        @Transactional
        public void transfer(Long fromId,Long toId,BigDecimal amount){
            if (amount.compareTo(BigDecimal.ZERO) < 0) {
                throw new RuntimeException("Amount must be positive");
            }
            if (fromId.equals(toId)) {
                throw new RuntimeException("Cannot transfer to the same account");
            }
            Account Sender = getAccountById(fromId);
            Account Receiver = getAccountById(toId);
            if(Sender.getBalance().compareTo(amount) <= 0){
                throw new RuntimeException("Sender doesn't have enough balance");
            }
            Sender.setBalance(Sender.getBalance().subtract(amount));
            Receiver.setBalance(Receiver.getBalance().add(amount));
            repo.save(Sender);
            repo.save(Receiver);
        }
    }
