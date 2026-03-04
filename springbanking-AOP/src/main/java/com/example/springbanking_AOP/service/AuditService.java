package com.example.springbanking_AOP.service;

import org.springframework.stereotype.Service;

@Service
public class AuditService {
    public void audit(String action){
        System.out.println("Audit log:" +action);
    }
}
