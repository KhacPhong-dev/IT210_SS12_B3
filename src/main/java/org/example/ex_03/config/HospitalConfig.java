package org.example.ex_03.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
public class HospitalConfig {

    @Value("${hospital.name}")
    private String name;

    @Value("${hospital.hotline}")
    private String hotline;

    @Value("${hospital.db.ip}")
    private String dbIp;

    @PostConstruct
    public void init() {
        System.out.println("Hospital Name: " + name);
        System.out.println("Hotline: " + hotline);
        System.out.println("Database IP: " + dbIp);
    }
}

