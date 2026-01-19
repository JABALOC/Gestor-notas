package com.hibernate.gestor_notas.service;

import com.hibernate.gestor_notas.entity.Note;

import java.util.List;
import java.util.Optional;

public interface NoteService {

    Note createNote(Note note);

    Optional<Note> update(Long id, Note note);

    List<Note> findAll();

    Optional<Note> findById(Long id);

    void deleteById(Long id);
}
