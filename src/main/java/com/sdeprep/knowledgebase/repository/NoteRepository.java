package com.sdeprep.knowledgebase.repository;

import com.sdeprep.knowledgebase.entity.Note;
import com.sdeprep.knowledgebase.entity.NoteType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {
    List<Note> findAllByType(NoteType type);
}
