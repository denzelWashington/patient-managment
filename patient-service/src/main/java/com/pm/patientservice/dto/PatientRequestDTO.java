package com.pm.patientservice.dto;

import com.pm.patientservice.dto.validation.PatientCreate;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;


@Getter
@Setter
public class PatientRequestDTO {

    @NotBlank(message = "le nom est obligatoire")
    @Size(min = 1, max = 50, message = "le nom doit etre compris entre 1 et 50 caracteres")
    private String name;

    @NotBlank(message = "l'email est obligatoire")
    @Email(message = "format non valide pour l'email")
    private String email;

    @NotBlank(message = "l'adresse est obligatoire")
    private String address;

    @NotNull(message = "la date d'anniverssaire est obligatoire")
    @Past(message = "la date d'anniversaire doit être dans le passé")
    private LocalDate dateOfBirth;

    @NotNull(groups = PatientCreate.class, message = "la date d'enregitrement est obligatoire")
    @PastOrPresent(groups = PatientCreate.class, message = "la date d'enregistrement ne peut pas être dans le futur")
    private LocalDate registeredDate;

}
