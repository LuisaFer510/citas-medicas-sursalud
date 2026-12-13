package com.sursalud.citas_medicas.service;

import com.sursalud.citas_medicas.model.Cita;
import com.sursalud.citas_medicas.model.Medico;
import com.sursalud.citas_medicas.model.Paciente;
import com.sursalud.citas_medicas.repository.CitaRepository;
import com.sursalud.citas_medicas.repository.MedicoRepository;
import com.sursalud.citas_medicas.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CitaService {

    @Autowired
    private CitaRepository citaRepository;

    @Autowired
    private PacienteRepository pacienteRepository;

    @Autowired
    private MedicoRepository medicoRepository;

    public List<Cita> listarCitas() {
        return citaRepository.findAll();
    }

    public Cita crearCita(Cita cita) {
        if (cita.getPaciente() == null || cita.getPaciente().getId() == null) {
            throw new IllegalArgumentException("Debe especificar el ID del paciente.");
        }
        if (cita.getMedico() == null || cita.getMedico().getId() == null) {
            throw new IllegalArgumentException("Debe especificar el ID del médico.");
        }

        Paciente paciente = pacienteRepository.findById(cita.getPaciente().getId())
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado con ID: " + cita.getPaciente().getId()));

        Medico medico = medicoRepository.findById(cita.getMedico().getId())
                .orElseThrow(() -> new RuntimeException("Médico no encontrado con ID: " + cita.getMedico().getId()));

        // Validación de negocio: evitar duplicidad de citas para el mismo médico en la misma fecha y hora
        boolean existeDuplicada = citaRepository.existsByMedicoIdAndFechaAndHoraAndEstadoNot(
                medico.getId(), cita.getFecha(), cita.getHora(), "CANCELADA"
        );
        if (existeDuplicada) {
            throw new IllegalStateException("El médico ya tiene una cita programada en esa fecha y hora.");
        }

        cita.setPaciente(paciente);
        cita.setMedico(medico);
        if (cita.getEstado() == null || cita.getEstado().isBlank()) {
            cita.setEstado("PROGRAMADA");
        }

        return citaRepository.save(cita);
    }

    public void cancelarCita(Long id) {
        Cita cita = citaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cita no encontrada con ID: " + id));
        cita.setEstado("CANCELADA");
        citaRepository.save(cita);
    }
}
