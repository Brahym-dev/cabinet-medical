package com.cabinetMed.cabinetMedical.mapper;

import com.cabinetMed.cabinetMedical.DTOs.ConsultationCreateDto;
import com.cabinetMed.cabinetMedical.DTOs.ConsultationResponseDto;
import com.cabinetMed.cabinetMedical.entities.Consultation;

public class ConsultationMapper {

      public static Consultation toEntity(ConsultationCreateDto ConsultationCreateDto) {
        return Consultation.builder()
                .dateConsultation(ConsultationCreateDto.dateConsultation())
                .diagnostique(ConsultationCreateDto.diagnostique())
                .observation(ConsultationCreateDto.observation())
                .resultat(ConsultationCreateDto.resultat())
                .antecedentFamiliaux(ConsultationCreateDto.antecedentFamiliaux())
                .antecedentsChurirgicaux(ConsultationCreateDto.antecedentsChurirgicaux())
                .antecedentsMedicaux(ConsultationCreateDto.antecedentsMedicaux())
                .poids(ConsultationCreateDto.poids())
                .taille(ConsultationCreateDto.taille())
                .temperature(ConsultationCreateDto.temperature())
                .frequenceCardiaque(ConsultationCreateDto.frequenceCardiaque())
                .glycemie(ConsultationCreateDto.glycemie())
                .pressionArterielle(ConsultationCreateDto.pressionArterielle())
                .montantConsultation(ConsultationCreateDto.montantConsultation())
                .montantTotal(ConsultationCreateDto.montantTotal())
                .build();
    }
//
//
//
    public static ConsultationResponseDto toResponse(Consultation consultation) {
        return new ConsultationResponseDto(
                consultation.getId(),
                consultation.getDateConsultation(),
                consultation.getDiagnostique(),
                consultation.getObservation(),
                consultation.getResultat(),
                consultation.getAntecedentFamiliaux(),
                consultation.getAntecedentsChurirgicaux(),
                consultation.getAntecedentsMedicaux(),
                consultation.getPoids(),
                consultation.getTaille(),
                consultation.getTemperature(),
                consultation.getFrequenceCardiaque(),
                consultation.getGlycemie(),
                consultation.getPressionArterielle(),
                consultation.getMontantConsultation(),
                consultation.getMontantTotal(),
                consultation.getMotifConsultation().getDesignation(),
                PatientMapper.toResponseShort(consultation.getPatient())
                );
    }
}
