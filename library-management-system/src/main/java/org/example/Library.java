package org.example;

import java.util.ArrayList;
public class Library {

    // this class menages the Library collection.
    // Arraylist stores all the books in the library.

    private ArrayList<Book> books = new ArrayList<>();
    // this method adds a book to the arraylist.

    public void addBook(Book book){
        books. add(book);
        System.out.println("Book added " + book.getTitle());
    }

    // this method removes the book using it's Id number.

    public void removeBook(int id){
        books.removeIf(book -> book.getId() == id);
        System.out.println("Book removed with ID " + id);
    }

    //

}
