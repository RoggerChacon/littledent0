package com.littledent0.littledent0.repository;

import com.littledent0.littledent0.model.Cita;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CitaRepository extends JpaRepository<Cita, Long> {

    List<Cita> findByDniContainingIgnoreCaseOrPacienteContainingIgnoreCaseOrTratamientoContainingIgnoreCase(
            String dni, String paciente, String tratamiento
    );
}
