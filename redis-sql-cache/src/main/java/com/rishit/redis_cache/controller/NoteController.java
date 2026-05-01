package com.rishit.redis_cache.controller;


import com.rishit.redis_cache.entity.Note;
import com.rishit.redis_cache.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/note")
public class NoteController {

    @Autowired
    public NoteService noteService;

    @PostMapping("/save")
    public ResponseEntity<Note> saveNote(@RequestBody Note note){
        return ResponseEntity.status(HttpStatus.CREATED).body(noteService.createNote(note));
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<Note>> getAll(){
        return ResponseEntity.ok(noteService.getAll());
    }

    @GetMapping("/{noteId}")
    public ResponseEntity<Note> getNote(@PathVariable String noteId){
        return ResponseEntity.ok(noteService.getById(noteId));
    }

    @PutMapping("/{noteId}")
    public ResponseEntity<Note> updateNote(@RequestBody Note note, @PathVariable String noteId){
        return ResponseEntity.ok(noteService.updateNote(noteId, note));
    }


    @DeleteMapping("/{noteId}")
    @ResponseStatus(HttpStatus.OK)
    public void delete(@PathVariable String noteId){
        noteService.deleteNote(noteId);
    }

}
