package com.norsys.prestatime;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

@SpringBootApplication(exclude = { SecurityAutoConfiguration.class })
public class PrestaTimeApplication {

    public static void main(String[] args) {
        SpringApplication.run(PrestaTimeApplication.class, args);
    }
}
