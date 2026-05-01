package com.rishit.redis_cache.service;


import com.rishit.redis_cache.entity.Note;
import com.rishit.redis_cache.repositories.NoteRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class NoteService {

    private NoteRepository noteRepository;

    public NoteService(NoteRepository noteRepository){
        this.noteRepository = noteRepository;
    }


    @CachePut(value = "notes", key = "#result.id")
    public Note createNote(Note note){
        note.setId(UUID.randomUUID().toString());
        return noteRepository.save(note);
    }

    public List<Note> getAll(){
        return noteRepository.findAll();
    }

    @Cacheable(value = "notes", key = "#noteId")
    public Note getById(String noteId){
        return noteRepository.findById(noteId).orElseThrow(() -> new RuntimeException("Note with given id not found"));
    }

    @CachePut(value = "notes", key = "#noteId")
    public Note updateNote(String noteId, Note note){
        Note note1 = noteRepository.findById(noteId).orElseThrow(() -> new RuntimeException("Note with given id not found"));
        note1.setTitle(note.getTitle());
        note1.setContent(note.getContent());
        note1.setLive(note.isLive());

        return noteRepository.save(note1);
    }

    @CacheEvict(value = "notes", key = "#noteId")
    public void deleteNote(String noteId){
        Note note = noteRepository.findById(noteId).orElseThrow(() -> new RuntimeException("Note with given id not found"));
        noteRepository.delete(note);
    }
}
