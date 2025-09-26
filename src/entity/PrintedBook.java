package entity;

import jakarta.persistence.Entity;

@Entity
public class PrintedBook extends Book {
    private int numberOfPages;

    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }
}
