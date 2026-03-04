package com.example.springbanking_AOP.service;

import com.example.springbanking_AOP.annotation.TrackExecution;
import org.springframework.stereotype.Service;

@Service
public class BankService {
    private int bal = 1000;

    @TrackExecution
    public void deposit(int amount) {
        bal += amount;
    }

    @TrackExecution
    public void withdraw(int amount) {
        if (amount > bal) {
            throw new RuntimeException("Insufficient balance");
        }
        bal -= amount;
    }

    public int getBalance() {
        return bal;
    }

}
