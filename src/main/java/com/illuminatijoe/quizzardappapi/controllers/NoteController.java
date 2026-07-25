package com.illuminatijoe.quizzardappapi.controllers;

import com.illuminatijoe.quizzardappapi.domain.Note;
import com.illuminatijoe.quizzardappapi.repositories.NoteRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NoteController {
    @Autowired
    NoteRepository repository;

    @GetMapping("/notes/{id}")
    public ResponseEntity<List<Note>> getAllByUserId(@PathVariable Long userId) {
        List<Note> notes = repository.findByUserId(userId);
        return ResponseEntity.ok(notes);
    }
}
