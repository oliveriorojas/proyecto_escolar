package com.proyecto.escolar.services;


import com.proyecto.escolar.model.Alumno;
import com.proyecto.escolar.repository.AlumnoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlumnoService {
    @Autowired
    private AlumnoRepository alumnoRepository;

    public List<Alumno> traerAlumnos() {
        return alumnoRepository.findAll();
    }

    public Optional<Alumno> traerUnAlumno(Long id) {
        return alumnoRepository.findById(id);
    }

    public Alumno insertarAlumno( Alumno alumno) {
        return alumnoRepository.save(alumno);

    }

    public Optional<Alumno> actualizarAlumno( Long id,  Alumno alumno) {
        return alumnoRepository.findById(id).map(alumnoExistente -> {
            alumnoExistente.setNombre(alumno.getNombre());
            alumnoExistente.setApPaterno(alumno.getApPaterno());
            alumnoExistente.setApMaterno(alumno.getApMaterno());
            alumnoExistente.setEmail(alumno.getEmail());
            alumnoExistente.setNumeroControl(alumno.getNumeroControl());
            alumnoExistente.setCarrera(alumno.getCarrera());
            alumnoExistente.setImagenURL(alumno.getImagenURL());
            return alumnoRepository.save(alumnoExistente);
        });
    }

    public void eliminarAlumno(Long id) {
        alumnoRepository.deleteById(id);
    }
}
