package com.example.biblioteca.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@NoArgsConstructor
public class Persona {
    private String nombre;
    private String apellido;
    private String email;
    private String telefono;
    private String direccion;
    private String contrasenia;
}
