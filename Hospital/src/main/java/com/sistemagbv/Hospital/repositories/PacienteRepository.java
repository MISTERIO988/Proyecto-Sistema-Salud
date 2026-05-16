package com.sistemagbv.Hospital.repositories;

import com.sistemagbv.Hospital.models.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
// Esta pequeña línea le da a Java el poder de Guardar, Buscar, Actualizar y
// Borrar pacientes en MySQL automáticamente
public interface PacienteRepository extends JpaRepository<Paciente, Integer> {
}