package com.hibernate.gestor_notas.controller;

import com.hibernate.gestor_notas.entity.Note;
import com.hibernate.gestor_notas.service.NoteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/notes")
@RequiredArgsConstructor
public class NoteController {


    private final NoteService noteService;


    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public Note createNote(@Valid @RequestBody Note note) {
        return noteService.createNote(note);
    }

    @GetMapping("/all")
    public List<Note> getNotes() {
        return noteService.findAll();
    }
//
    @GetMapping("note/{id}")
    public Optional<Note> findById(@PathVariable Long id) {
        return noteService.findById(id);
    }

    @PutMapping("/update/{id}")
    public Optional<Note> update(@PathVariable Long id, @RequestBody Note note) {
        return noteService.update(id, note);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteById(@PathVariable Long id) {
        noteService.deleteById(id);
    }

}
