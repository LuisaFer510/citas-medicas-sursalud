package com.sursalud.citas_medicas.controller;

import com.sursalud.citas_medicas.model.Medico;
import com.sursalud.citas_medicas.service.MedicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medicos")
public class MedicoController {

    @Autowired
    private MedicoService medicoService;

    @GetMapping
    public ResponseEntity<List<Medico>> consultarMedicos() {
        return ResponseEntity.ok(medicoService.listarMedicos());
    }

    @PostMapping
    public ResponseEntity<Medico> crearMedico(@RequestBody Medico medico) {
        Medico nuevo = medicoService.crearMedico(medico);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }
}
