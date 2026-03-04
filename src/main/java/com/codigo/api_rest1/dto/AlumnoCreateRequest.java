package com.codigo.api_rest1.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record AlumnoCreateRequest(@NotBlank String nombre,
                                  @Min(1) int edad) {

    // se crea como RECORD (a partir de java 16) es un tipo clase, sirve para representar datos sin excribir codigo repetitivo
    // con el Record ya no es necesario crear getters y setter
    // @NotBlack y @Min son validaciones

    // AlumnoCreateRequest funciona como INPUT un nombre y una edad, y luego se creará con el ID




}
