package com.rishit.redis_cache.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name="notes")
public class Note implements Serializable {

    @Id
    private String id;
    private String title;
    private String content;
    private boolean live = false;
    private Date addDate;

    public Note(String id, String title, String content, boolean live, Date addDate) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.live = live;
        this.addDate = addDate;
    }

    public Note() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public boolean isLive() {
        return live;
    }

    public void setLive(boolean live) {
        this.live = live;
    }

    public Date getAddDate() {
        return addDate;
    }

    public void setAddDate(Date addDate) {
        this.addDate = addDate;
    }
}