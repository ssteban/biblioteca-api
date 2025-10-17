package com.example.biblioteca;

import com.example.biblioteca.models.Book;
import com.example.biblioteca.models.listBook;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BibliotecaApplication {

    public static void main(String[] args) {
        SpringApplication.run(BibliotecaApplication.class, args);
    }

    @Bean
    public listBook bookList() {
        return new listBook();
    }

    @Bean
    public CommandLineRunner demo(listBook bookList) {
        return (args) -> {
            Book a = new Book(1, "Cien años de soledad", "Gabriel García Márquez", "1967");
            Book b = new Book(2, "1984", "George Orwell", "1949");
            Book c = new Book(3, "El nombre del viento", "Patrick Rothfuss", "2007");
            Book d = new Book(4, "Don Quijote de la Mancha", "Miguel de Cervantes", "1605");
            Book e = new Book(5, "Fahrenheit 451", "Ray Bradbury", "1953");
            Book f = new Book(6, "La sombra del viento", "Carlos Ruiz Zafón", "2001");
            Book g = new Book(7, "Crónica de una muerte anunciada", "Gabriel García Márquez", "1981");
            Book h = new Book(8, "El principito", "Antoine de Saint-Exupéry", "1943");
            Book i = new Book(9, "Los juegos del hambre", "Suzanne Collins", "2008");
            Book j = new Book(10, "Orgullo y prejuicio", "Jane Austen", "1813");

            bookList.agregar(a);
            bookList.agregar(b);
            bookList.agregar(c);
            bookList.agregar(d);
            bookList.agregar(e);
            bookList.agregar(f);
            bookList.agregar(g);
            bookList.agregar(h);
            bookList.agregar(i);
            bookList.agregar(j);
        };
    }

}
