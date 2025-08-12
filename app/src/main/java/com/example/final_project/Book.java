package com.example.final_project;

import java.io.Serializable;

public class Book implements Serializable {
    private int id ;
    private String title;
    private String author;
    private String category;
    private String description;

    public Book(int id , String title , String author , String category , String description){
        this.id=id;
        this.author=author;
        this.description=description;
        this.category=category;
        this.title=title;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
