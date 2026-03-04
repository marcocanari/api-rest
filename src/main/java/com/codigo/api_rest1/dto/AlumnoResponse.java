package com.codigo.api_rest1.dto;

import java.util.UUID;

public record AlumnoResponse(UUID id,
                             String nombre,
                             int edad) {
    // luego de crear el alumno se respondera con el ID, NOMBRE y EDAD del alumno

}
