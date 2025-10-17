package com.example.biblioteca.models;

import java.util.ArrayList;
import java.util.List;

public class listBook {
    private List<Book> books = new ArrayList<>();

    public void agregar(Book book) {
        books.add(book);
    }

    public List<Book> getBooks() {
        return books;
    }



}
