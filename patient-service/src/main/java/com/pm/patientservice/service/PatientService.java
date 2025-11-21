package com.pm.patientservice.service;

import com.pm.patientservice.dto.PatientRequestDTO;
import com.pm.patientservice.dto.PatientResponseDTO;
import com.pm.patientservice.exceptions.EmailAlreadyExistsException;
import com.pm.patientservice.exceptions.PatientDoesNotExist;
import com.pm.patientservice.grpc.BillingServiceGrpcClient;
import com.pm.patientservice.mappers.PatientMapper;
import com.pm.patientservice.model.Patient;
import com.pm.patientservice.repositories.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class PatientService {

    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;
    private final BillingServiceGrpcClient billingServiceGrpcClient;

    PatientService(PatientRepository patientRepository, PatientMapper patientMapper,
                   BillingServiceGrpcClient billingServiceGrpcClient) {
        this.patientRepository = patientRepository;
        this.patientMapper = patientMapper;
        this.billingServiceGrpcClient = billingServiceGrpcClient;
    }

    public List<PatientResponseDTO> getAllPatients() {
        return patientRepository.findAll()
                .stream()
                .map(patientMapper::toPatientResponseDTO)
                .collect(Collectors.toList());
    }

    public PatientResponseDTO savePatient(PatientRequestDTO patientRequestDTO) {
        Patient p;
        p = patientMapper.toPatientModel(patientRequestDTO);

        if (!patientRepository.existsByEmail(patientRequestDTO.getEmail())) {
            patientRepository.save(p);
            billingServiceGrpcClient.createBillingAccount("11", patientRequestDTO.getName(),
                    patientRequestDTO.getEmail());
            return patientMapper.toPatientResponseDTO(p);
        } else {
            throw new EmailAlreadyExistsException("l'email exist dans la base de donnée " + patientRequestDTO.getEmail());
        }
    }

    public PatientResponseDTO updatePatient(UUID uuid, PatientRequestDTO patientRequestDTO) {
        Patient p;
        p = patientMapper.toPatientModel(patientRequestDTO);
        p.setId(uuid);

        Patient patientFounded = patientRepository.findById(uuid).orElseThrow(
                () -> new PatientDoesNotExist("le patient identfié par " + uuid + " n'existe pas")
        );

        if (patientRepository.existsByEmailAndIdNot(patientRequestDTO.getEmail(), uuid)) {
            throw new EmailAlreadyExistsException("l'email existe déja");
        }

        p.setRegisteredDate(patientFounded.getRegisteredDate());
        Patient p2 = patientRepository.save(p);
        return patientMapper.toPatientResponseDTO(p2);

    }

    public void deletePatient(UUID uuid) {
        patientRepository.deleteById(uuid);
    }


}
