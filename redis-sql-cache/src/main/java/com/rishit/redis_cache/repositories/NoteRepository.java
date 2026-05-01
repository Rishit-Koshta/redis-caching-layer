package com.rishit.redis_cache.repositories;


import com.rishit.redis_cache.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;


public interface NoteRepository extends JpaRepository<Note,String> {

}
