package com.codigo.api_rest1;

import com.codigo.api_rest1.model.Alumno;
import com.codigo.api_rest1.repository.AlumnoInMemoryRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Optional;
import java.util.UUID;

@SpringBootApplication
public class ApiRest1Application {

	public static void main(String[] args) {
		SpringApplication.run(ApiRest1Application.class, args);
		//AlumnoInMemoryRepository repository = new AlumnoInMemoryRepository();

		//UUID idJuan = UUID.randomUUID();
		//repository.save(new Alumno(idJuan, "Juan", 22));

		//Optional<Alumno> alumnoEncontrado = repository.findByID(idJuan);

		//if (alumnoEncontrado.isPresent()){
		//	System.out.println("Alumno encontrado: "+ alumnoEncontrado.get().getNombre());
		//}
	}

}
