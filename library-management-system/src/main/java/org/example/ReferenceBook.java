
package org.example;

public class ReferenceBook extends Book {
    private int editionNumber;

    // constructore
    public ReferenceBook(String title, String author, int id, int editionNumber) {
        // super calls the parent constructor fields to the child
        super(title, author, id);
        // this is for genre
        this.editionNumber = editionNumber;
    }
// this overrides the parent getDescription() method.

    @Override
    public String getDescription(){
        return super.getDescription() + " , Edition: " + editionNumber;
    }




}
