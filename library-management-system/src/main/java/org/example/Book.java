package org.example;

import javax.lang.model.element.NestingKind;

public class Book {
    // Every book has a title and author and unique ID number.

    private String title;
    private String author;
    private int id;

    // constructor

    public Book (String title, String author, int id) {
        this.title = title;
        this.author = author;
        this.id = id;
    }

    // getter method for title
    public String getTitle(){
        return title;
    }

    // getter method for author
    public String getAuthor(){
        return author;
    }

    // getter method for id
    public int getId(){
        return id;
    }

}