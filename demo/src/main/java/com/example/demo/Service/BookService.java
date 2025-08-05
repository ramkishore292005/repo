package com.example.demo.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Model.Book;
import com.example.demo.Repository.BookRepo;

@Service
public class BookService {

    @Autowired
    private BookRepo bookRepo;

    public Book postBook(Book book) {
        return bookRepo.save(book);
    }

    public List<Book> getAllBook() {
        return bookRepo.findAll();
    }

    public Optional<Book> getBookById(Long id) {
        return bookRepo.findById(id);
    }

    public Book updateBook(Long id, Book updatedBook) {
    return bookRepo.findById(id).map(book -> {
        book.setBookTitle(updatedBook.getBookTitle());
        book.setAuthorName(updatedBook.getAuthorName());
        book.setGenre(updatedBook.getGenre());
        book.setIsbn(updatedBook.getIsbn());
        book.setPublisher(updatedBook.getPublisher());
        book.setYearPublished(updatedBook.getYearPublished());
        return bookRepo.save(book);
    }).orElse(null);
}


    public boolean deleteBook(Long id) {
        if (bookRepo.existsById(id)) {
            bookRepo.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
}
