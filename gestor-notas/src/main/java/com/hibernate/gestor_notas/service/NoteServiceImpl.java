package com.hibernate.gestor_notas.service;

import com.hibernate.gestor_notas.entity.Note;
import com.hibernate.gestor_notas.repository.NoteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Slf4j
@Service
public class NoteServiceImpl implements NoteService {

    private final NoteRepository noteRepository;

    @Override
    public Note createNote(Note note) {
        log.info("Creando nueva nota con título: '{}'", note.getTitle());
        note.setCreatedAt(LocalDateTime.now());
        Note savedNote = noteRepository.save(note);
        log.info("Nota creada exitosamente con ID: {}", savedNote.getId());
        return savedNote;
    }

    @Override
    public Optional<Note> update(Long id, Note note) {
        if (!noteRepository.existsById(id)) {

        }
    }

    @Override
    public List<Note> findAll() {
        return noteRepository.findAll();
    }

    @Override
    public Optional<Note> findById(Long id) {
        return noteRepository.findById(id);
    }

    @Override
    public void deleteById(Long id) {
        noteRepository.deleteById(id);
    }


}
