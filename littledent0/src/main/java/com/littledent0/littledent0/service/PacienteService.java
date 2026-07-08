package com.littledent0.littledent0.service;

import com.littledent0.littledent0.model.Paciente;
import com.littledent0.littledent0.repository.PacienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteService {

    private final PacienteRepository repo;

    public PacienteService(PacienteRepository repo) {
        this.repo = repo;
    }

    public Paciente guardar(Paciente p) { return repo.save(p); }

    public List<Paciente> listar() { return repo.findAll(); }

    public Paciente buscarPorId(Integer id) { return repo.findById(id).orElse(null); }

    public Paciente buscarPorDni(String dni) { return repo.findByDni(dni).orElse(null); }

    public void eliminar(Integer id) { repo.deleteById(id); }
}
