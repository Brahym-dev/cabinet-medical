package com.cabinetMed.cabinetMedical.DTOs;



import com.cabinetMed.cabinetMedical.entities.Consultation;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;

import java.util.Date;

public record ConsultationCreateDto(
    @NotNull
    @JsonFormat(pattern = "yyyy-MM-dd")
    Date dateConsultation,
    String diagnostique,
    String observation,
    String resultat,
    String antecedentFamiliaux,
    String antecedentsChurirgicaux,
    String antecedentsMedicaux,
    double poids,
    double taille,
    double temperature,
    String frequenceCardiaque,
    String glycemie,
    double pressionArterielle,
    double montantConsultation,
    double montantTotal,
    @NotNull(message = "motifConsultationId is required.")
    Long motifConsultationId,
    @NotNull(message = "patientId is required.")
    Long patientId
){}


