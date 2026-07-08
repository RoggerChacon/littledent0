package com.littledent0.littledent0.repository;

import com.littledent0.littledent0.model.Receta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RecetaRepository extends JpaRepository<Receta, Long> {

    List<Receta> findByNombrePacienteContainingIgnoreCaseOrDniPacienteContainingIgnoreCaseOrMedicamentoContainingIgnoreCase(
            String nombre, String dni, String medicamento
    );
}
