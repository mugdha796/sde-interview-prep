package com.sdeprep.knowledgebase.controller;

import com.sdeprep.knowledgebase.entity.Note;
import com.sdeprep.knowledgebase.entity.NoteType;
import com.sdeprep.knowledgebase.service.NoteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/notes")
public class NoteController {
    public final NoteService service;

    public NoteController(NoteService service) {
        this.service = service;
    }
    @PostMapping
    public Note createNote(@RequestBody Note note){
        return service.saveNote(note);
    }

    @GetMapping
    public List<Note> getAllProblems(){
        return service.getAllNotes();
    }

    @GetMapping("/{id}")
    public Optional<Note> getNoteById(@PathVariable Long id){
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public Note updateNote(@PathVariable Long id,@RequestBody Note newNote){
        return service.updateNote(id, newNote);
    }

    @DeleteMapping("/{id}")
    public void deleteNote(@PathVariable Long id){
        service.deleteNode(id);
    }

    @GetMapping("/type/{type}")
    public List<Note> getNotesByType(@PathVariable NoteType type) {
        return service.getNotesByType(type);
    }


}
