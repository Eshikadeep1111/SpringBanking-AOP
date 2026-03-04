package com.example.springbanking_AOP.controller;
import com.example.springbanking_AOP.service.BankService;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/bank")
public class BankController {
    private final BankService bankService;

    public BankController(BankService bankService){
        this.bankService = bankService;
    }
    @PostMapping("/deposit")
    public String deposit(@RequestParam int amount){
        bankService.deposit(amount);
        return "Deposited successfully";
    }

    @PostMapping("/withdraw")
    public String withdraw(@RequestParam int amount)  {
    bankService.withdraw(amount);
    return "withdraw successfull";
    }

    @GetMapping("/balance")
    public int balance(){
        return bankService.getBalance();
    }
}
