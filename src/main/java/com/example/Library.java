package com.example;

import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "library")
@XmlAccessorType(XmlAccessType.FIELD)
public class Library {

    @XmlElementWrapper(name = "books")
    @XmlElement(name = "book")
    private List<Book> books;

    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Library:\n");
        for (Book book : books) {
            sb.append("  Book ID: ").append(book.getId()).append("\n");
            sb.append("    Title: ").append(book.getTitle()).append("\n");
            sb.append("    Author: ").append(book.getAuthor()).append("\n");
            sb.append("    Year: ").append(book.getYear()).append("\n");
            sb.append("    Price: ").append(book.getPrice().getValue())
                    .append(" ").append(book.getPrice().getCurrency()).append("\n");
        }
        return sb.toString();
    }
}

