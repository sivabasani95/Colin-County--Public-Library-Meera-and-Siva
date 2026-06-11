package org.example;

public class FictionBook extends Book {
    private String genre;

    // constructore
    public FictionBook(String title, String author, int id, String genre) {
        // super calls the parent constructor fields to the child
        super(title, author, id);
        // this is for genre
        this.genre = genre;
    }

         // this overrides the parent getDiscription method.
        // It adds all book edition number information

        @Override
                public String getDiscription(){
        return super.getDiscription() + " , Edition: " + editionNumber;
        }




}
