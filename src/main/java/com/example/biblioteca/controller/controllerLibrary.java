package com.example.biblioteca.controller;

import com.example.biblioteca.models.Book;
import com.example.biblioteca.models.listBook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/library")
public class controllerLibrary {

    private final listBook bookList;

    @Autowired
    public controllerLibrary(listBook bookList) {
        this.bookList = bookList;
    }

    @GetMapping("/get-all-books")
    public List<Book> getBooks() {
        return bookList.getBooks();
    }

    @GetMapping("/get-book/{id}")
    public Object getBookById(@PathVariable int id) {
        List<Book> books = bookList.getBooks();
        for (Book book : books) {
            if (book.getIdBook()==id){
                return book;
            }
        }
        return "No se a encontrado el libro con el ID buscado.";
    }

}
