package com.example.demo.Model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name="book")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Bookid;
    private String bookTitle;
    private String authorName;
    private String genre;
    private String isbn;
    private String publisher;
    private String yearPublished;
}