package com.illuminatijoe.quizzardappapi.config;

import com.illuminatijoe.quizzardappapi.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final UserRepository repository;

    public DataLoader(UserRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) throws Exception {
        //        repository.save(User.builder()
        //                .build());
        //        repository.save(new User("Jane", "Doe"));
        //        repository.save(new User("Pat", "Dawson"));
    }
}
