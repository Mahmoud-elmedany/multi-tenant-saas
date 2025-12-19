package org.example.multitenantsaas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@EntityScan(basePackages = "org.example.multitenantsaas.Entity")

@SpringBootApplication
public class MultiTenantSaaSApplication {

    public static void main(String[] args) {
        SpringApplication.run(MultiTenantSaaSApplication.class, args);
    }

}
