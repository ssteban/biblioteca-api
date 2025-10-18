package com.example.biblioteca;

import com.example.biblioteca.models.Book;
import com.example.biblioteca.models.listBook;
import com.example.biblioteca.models.listUser;
import com.example.biblioteca.models.User;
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
    public CommandLineRunner demoBooks(listBook bookList) {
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

    @Bean
    public listUser userList(){return new listUser();}

    @Bean
    public CommandLineRunner demoUsers(listUser userList){
        return (args) -> {
            User a = User.builder().nombre("Laura").apellido("Gómez").email("laura.gomez@example.com").telefono("3001234567").direccion("Calle 10 #5-20").contrasenia("clave123").build();
            User b = User.builder().nombre("Carlos").apellido("Pérez").email("carlos.perez@example.com").telefono("3019876543").direccion("Carrera 7 #45-89").contrasenia("segura456").build();
            User c = User.builder().nombre("Ana").apellido("Martínez").email("ana.martinez@example.com").telefono("3025551122").direccion("Av. Libertador #100").contrasenia("pass789").build();
            User d = User.builder().nombre("Julián").apellido("Rodríguez").email("julian.rod@example.com").telefono("3034447788").direccion("Calle 23 #12-34").contrasenia("julian321").build();
            User e = User.builder().nombre("Sofía").apellido("López").email("sofia.lopez@example.com").telefono("3043332211").direccion("Cra 50 #30-10").contrasenia("sofia456").build();

            userList.agregarUser(a);
            userList.agregarUser(b);
            userList.agregarUser(c);
            userList.agregarUser(d);
            userList.agregarUser(e);
        };
    }


}