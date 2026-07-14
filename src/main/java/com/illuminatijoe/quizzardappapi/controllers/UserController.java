package com.illuminatijoe.quizzardappapi.controllers;

import com.illuminatijoe.quizzardappapi.domain.User;
import com.illuminatijoe.quizzardappapi.repositories.UserRepository;
import com.illuminatijoe.quizzardappapi.repositories.dtos.UserDto;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class UserController {
    @Autowired private UserRepository repository;

    @GetMapping("/users")
    public ResponseEntity<List<UserDto>> getAll() {
        List<UserDto> users = repository.findAll().stream().map(UserDto::fromEntity).toList();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<UserDto> get(@PathVariable Long id) {
        return repository
                .findById(id)
                .map(UserDto::fromEntity)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/users/{id}")
    public ResponseEntity<?> update(
            @RequestBody User updatedUser, @PathVariable Long id, Authentication auth) {
        User currentUser = (User) auth.getPrincipal();
        if (currentUser != null && !currentUser.getId().equals(id)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        return repository
                .findById(id)
                .map(
                        existingUser -> {
                            existingUser.setFirstName(updatedUser.getFirstName());
                            existingUser.setLastName(updatedUser.getLastName());
                            User saved = repository.save(existingUser);
                            return ResponseEntity.ok(saved);
                        })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id, Authentication auth) {
        User currentUser = (User) auth.getPrincipal();
        if (currentUser != null && !currentUser.getId().equals(id)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        repository.deleteById(id);
        return ResponseEntity.ok("Deleted successfully");
    }
}
