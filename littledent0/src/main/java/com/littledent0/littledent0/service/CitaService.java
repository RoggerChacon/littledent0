package com.littledent0.littledent0.service;

import com.littledent0.littledent0.model.Cita;
import com.littledent0.littledent0.repository.CitaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CitaService {

    private final CitaRepository repo;

    public CitaService(CitaRepository repo) {
        this.repo = repo;
    }

    public List<Cita> listar() {
        return repo.findAll();
    }

    public Cita guardar(Cita cita) {
        return repo.save(cita);
    }

    public Cita buscarPorId(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }

    public List<Cita> buscar(String filtro) {
        return repo.findByDniContainingIgnoreCaseOrPacienteContainingIgnoreCaseOrTratamientoContainingIgnoreCase(
                filtro, filtro, filtro
        );
    }
}
