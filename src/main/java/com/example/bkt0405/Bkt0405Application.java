package com.example.bkt0405;


import com.example.bkt0405.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Bkt0405Application implements CommandLineRunner {
    @Autowired
    private CategoryService categoryService;

    public static void main(String[] args) {
        SpringApplication.run(Bkt0405Application.class, args);
    }
    @Override
    public void run(String... args) throws Exception {
        categoryService.dataSeed();
    }
}
