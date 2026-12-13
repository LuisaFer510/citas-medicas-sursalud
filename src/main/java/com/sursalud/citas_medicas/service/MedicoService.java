package com.sursalud.citas_medicas.service;

import com.sursalud.citas_medicas.model.Medico;
import com.sursalud.citas_medicas.repository.MedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicoService {

    @Autowired
    private MedicoRepository medicoRepository;

    public List<Medico> listarMedicos() {
        return medicoRepository.findAll();
    }

    public Medico crearMedico(Medico medico) {
        return medicoRepository.save(medico);
    }
}
