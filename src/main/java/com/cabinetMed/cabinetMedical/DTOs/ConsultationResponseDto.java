package com.cabinetMed.cabinetMedical.DTOs;



import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;

import java.util.Date;

public record ConsultationResponseDto(
    Long id,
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
    String motifConsultation,
    PatientResponseShortDto patient
){}


