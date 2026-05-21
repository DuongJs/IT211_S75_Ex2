package org.example.ss6_b2_javaservice;

import org.example.ss6_b2_javaservice.service.ProductService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@EnableAspectJAutoProxy
@SpringBootApplication
public class Ss6B2JavaServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(Ss6B2JavaServiceApplication.class, args);
    }

    @Bean
    public CommandLineRunner runner(ProductService productService) {

        return args -> productService.add() ;
    }
}
