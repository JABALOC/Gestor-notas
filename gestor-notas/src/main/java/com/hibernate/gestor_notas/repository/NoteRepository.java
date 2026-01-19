package com.hibernate.gestor_notas.repository;

import com.hibernate.gestor_notas.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NoteRepository extends JpaRepository<Note, Long> {
}
