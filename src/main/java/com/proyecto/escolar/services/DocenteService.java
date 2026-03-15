package com.proyecto.escolar.services;

import com.proyecto.escolar.model.Docente;
import com.proyecto.escolar.repository.DocenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DocenteService {

    @Autowired
    private DocenteRepository docenteRepository;

    public List<Docente> listarTodos() {
        return docenteRepository.findAll();
    }

    public Optional<Docente> buscarPorId(Long id) {
        return docenteRepository.findById(id);
    }

    public Docente guardar(Docente docente) {
        return docenteRepository.save(docente);
    }

    public Optional<Docente> actualizarDocente(Long id, Docente docente) {
        return docenteRepository.findById(id).map(docenteExistente -> {
            docenteExistente.setNumeroEmpleado(docente.getNumeroEmpleado());
            docenteExistente.setNombre(docente.getNombre());
            docenteExistente.setApellidos(docente.getApellidos());
            docenteExistente.setEmail(docente.getEmail());
            docenteExistente.setEspecialidad(docente.getEspecialidad());
            docenteExistente.setImagenURL(docente.getImagenURL());
            return docenteRepository.save(docenteExistente);
        });
    }

    public void eliminar(Long id) {
        docenteRepository.deleteById(id);
    }
}