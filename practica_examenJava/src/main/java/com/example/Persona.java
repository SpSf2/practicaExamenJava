package com.example;

import java.time.LocalDate;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.experimental.SuperBuilder;

@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Data
public class Persona {

    private String nombre;
    private String primerApellido;
    private String segundoApellido;
    private LocalDate fechaNacimiento;

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo ni vacío");
        }
        this.nombre = nombre.trim();
    }

    public void setPrimerApellido(String primerApellido) {
        if (primerApellido == null || primerApellido.trim().isEmpty()) {
            throw new IllegalArgumentException("El primer apellido no puede ser nulo ni vacío");
        }
        this.primerApellido = primerApellido.trim();
    }

    public void setSegundoApellido(String segundoApellido) {
        if (segundoApellido == null || segundoApellido.trim().isEmpty()) {
            throw new IllegalArgumentException("El segundo apellido no puede ser nulo ni vacío");
        }
        this.segundoApellido = segundoApellido.trim();
    }

    @Override
    public String toString() {
        return nombre + " " + primerApellido + " " + segundoApellido
                + " | Nacimiento: " + fechaNacimiento;
    }
}