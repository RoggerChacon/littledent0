package com.littledent0.littledent0.service;

import com.littledent0.littledent0.model.Receta;
import com.littledent0.littledent0.repository.RecetaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecetaService {

    private final RecetaRepository repo;

    public RecetaService(RecetaRepository repo) {
        this.repo = repo;
    }

    public List<Receta> listar() {
        return repo.findAll();
    }

    public Receta guardar(Receta r) {
        return repo.save(r);
    }

    public Receta buscarPorId(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }

    public List<Receta> buscar(String filtro) {
        return repo.findByNombrePacienteContainingIgnoreCaseOrDniPacienteContainingIgnoreCaseOrMedicamentoContainingIgnoreCase(
                filtro, filtro, filtro
        );
    }
}
