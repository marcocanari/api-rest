package com.codigo.api_rest1.service;

import com.codigo.api_rest1.dto.AlumnoCreateRequest;
import com.codigo.api_rest1.dto.AlumnoResponse;
import com.codigo.api_rest1.model.Alumno;
import com.codigo.api_rest1.repository.AlumnoInMemoryRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class AlumnoService {

    // aqui le pedimos a la base de datos que nos de la información, en este caso la lista de alumnos
    private final AlumnoInMemoryRepository alumnoInMemoryRepository;

    public AlumnoService(AlumnoInMemoryRepository alumnoInMemoryRepository){
        this.alumnoInMemoryRepository = alumnoInMemoryRepository;
    }

    // aqui debe devolver la respuesta
    public List<AlumnoResponse> listar(){

       // List<AlumnoResponse> listafinal = new ArrayList<>();

       // List<Alumno>

       // AlumnoResponse response = new AlumnoResponse();

        return alumnoInMemoryRepository.findAll()
                .stream()
                .map(a -> new AlumnoResponse(a.getId(), a.getNombre(), a.getEdad()))
                .toList();
        // .map sirve para apoyarnos a transformar los elementos del STREAM en un solo elemento AlumnoResponse
        // .toList finaliza el STREAM
    }

    public AlumnoResponse obtener(UUID id){
        Alumno alumno = alumnoInMemoryRepository.findByID(id).orElseThrow();
        return new AlumnoResponse(
                alumno.getId(),
                alumno.getNombre(),
                alumno.getEdad());


    }

    public AlumnoResponse crear(AlumnoCreateRequest alumnoCreateRequest){
        Alumno alumno = new Alumno(
                UUID.randomUUID(),
                alumnoCreateRequest.nombre(),
                alumnoCreateRequest.edad());

        alumnoInMemoryRepository.save(alumno); // aqui se ejecuta el guardado

        return new AlumnoResponse(alumno.getId(), alumno.getNombre(), alumno.getEdad());
    }


}
