package com.sistemagbv.Hospital.controllers;

import com.sistemagbv.Hospital.models.Paciente;
import com.sistemagbv.Hospital.repositories.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/pacientes") // Esta será nuestra ruta base oficial
public class PacienteController {

    @Autowired
    private PacienteRepository pacienteRepository; // Conectamos el túnel a MySQL

    // Cuando alguien entre a la ruta, ejecutamos esta función:
    @GetMapping
    public List<Paciente> obtenerTodosLosPacientes() {
        // ¡Magia! Esta sola línea va a MySQL, saca a todos los pacientes y los
        // convierte en JSON
        return pacienteRepository.findAll();
    }
}