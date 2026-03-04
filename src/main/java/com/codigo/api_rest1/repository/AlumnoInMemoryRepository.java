package com.codigo.api_rest1.repository;

import com.codigo.api_rest1.model.Alumno;

import java.util.*;

public class AlumnoInMemoryRepository {

    // aqui vamos a simular una base de datos
    // base de datos temporal en memoria
    private final Map<UUID, Alumno> data = new HashMap<>();
    // Map es un objeto que te permite almacenar una CLAVE y valor
    // Clave: UUDI y el valor sera el objeto ALUMNO

    public List<Alumno> findAll(){
        return new ArrayList<>(data.values());
        // devuelve la lista de todos los Alumnos
    }

    public Optional<Alumno> findByID(UUID id){
        return Optional.ofNullable(data.get(id));
        // sirve para hacer una busqueda por ID
        // el Optional si el valor de busqueda es nulo, el metodo devuelve un optional vacio, si existe devuelve un objeto alumno

        // sin Optional, se tendria que hacer una validación usando condicionales IF
    }

    public Alumno save(Alumno alumno){
        data.put(alumno.getId(), alumno);
        return alumno;
    }

    public void deleteById(UUID id){
        data.remove(id);
        // elimina alumno por ID
    }

}
