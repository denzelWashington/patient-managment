package com.pm.patientservice.mappers;

import com.pm.patientservice.dto.PatientRequestDTO;
import com.pm.patientservice.dto.PatientResponseDTO;
import com.pm.patientservice.model.Patient;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PatientMapper {

    PatientResponseDTO  toPatientResponseDTO(Patient patient);

    @Mapping(target = "registeredDate", ignore = true)
    Patient toPatientEntity(PatientResponseDTO patientResponseDTO);

    Patient toPatientModel(PatientRequestDTO patientRequestDTO);
}
