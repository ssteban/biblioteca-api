package com.example.biblioteca.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Book {
    private int idBook;
    private String titulo;
    private String autor;
    private String descripcion;
}
