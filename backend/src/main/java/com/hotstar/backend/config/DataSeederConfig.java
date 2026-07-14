package com.hotstar.backend.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class DataSeederConfig implements CommandLineRunner {

    private final AdminSeeder adminSeeder;

    @Override
    public void run(String... args) {

        adminSeeder.seedAdmin();
    }
}