package com.codigo.api_rest1.config;


import com.codigo.api_rest1.repository.AlumnoInMemoryRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public AlumnoInMemoryRepository alumnoInMemoryRepository(){
        return new AlumnoInMemoryRepository();
    }
    // AQUI SE CREA EL BEAN DEL OBJETO ALUMNO
    // Spring trabaja con BEANs


}
