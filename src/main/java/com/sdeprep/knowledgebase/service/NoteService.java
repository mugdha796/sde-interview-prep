package com.sdeprep.knowledgebase.service;

import com.sdeprep.knowledgebase.entity.Note;
import com.sdeprep.knowledgebase.entity.NoteType;
import com.sdeprep.knowledgebase.repository.NoteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NoteService {
    private final NoteRepository repository;

    public NoteService(NoteRepository repository) {
        this.repository = repository;
    }

    public Note saveNote(Note note){
        return repository.save(note);
    }

    public List<Note> getAllNotes(){
        return repository.findAll();
    }

    public Optional<Note> findById(Long id){
        return repository.findById(id);
    }

    public Note updateNote(Long id, Note newNote){
        Note note = repository.findById(id).orElseThrow(()-> new RuntimeException("Note not found"));
        note.setTitle(newNote.getTitle());
        note.setContent(newNote.getContent());
        return repository.save(note);

    }

    public List<Note> getNotesByType(NoteType type) {
        return repository.findAllByType(type);
    }

    public void deleteNode(Long id){
        repository.deleteById(id);
    }


}
