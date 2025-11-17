package com.pm.patientservice.controllers;

import com.pm.patientservice.dto.PatientRequestDTO;
import com.pm.patientservice.dto.PatientResponseDTO;
import com.pm.patientservice.dto.validation.PatientCreate;
import com.pm.patientservice.mappers.PatientMapper;
import com.pm.patientservice.service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.groups.Default;
import jakarta.websocket.server.PathParam;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(value = "api")
@Tag(name = "Patient opération", description = "les opérations qu'on peut faire sur le patient")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService, PatientMapper patientMapper) {
        this.patientService = patientService;
    }

    @GetMapping(path = "/patients")
    public ResponseEntity<List<PatientResponseDTO>> getPatients() {
        //return patientService.getAllPatients();
        List<PatientResponseDTO> patientResponseDTOList = patientService.getAllPatients();
        return ResponseEntity.ok().body(patientResponseDTOList);
    }
    @Operation(summary = "avec cette api on va créer un patient")
    @PostMapping(path = "/patient")
    public ResponseEntity<PatientResponseDTO> savePatient(@Validated({Default.class, PatientCreate.class}) @RequestBody PatientRequestDTO patientRequestDTO) {
        return ResponseEntity.ok().body(patientService.savePatient(patientRequestDTO));
    }

    @PutMapping(path = "/patient/{uuid}")
    public ResponseEntity<PatientResponseDTO> updatePatient(@PathVariable UUID uuid,
                                                            @Validated({Default.class}) @RequestBody PatientRequestDTO patientRequestDTO) {
        return ResponseEntity.ok().body(patientService.updatePatient(uuid, patientRequestDTO));
    }

    @DeleteMapping(path = "/patient/{uuid}")
    public ResponseEntity<Void> deletePatient(@PathVariable UUID uuid) {
        return ResponseEntity.noContent().build();
    }

}
