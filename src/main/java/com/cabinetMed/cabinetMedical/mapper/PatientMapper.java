package com.cabinetMed.cabinetMedical.mapper;

import com.cabinetMed.cabinetMedical.DTOs.PatientCreateDto;
import com.cabinetMed.cabinetMedical.DTOs.PatientResponseShortDto;
import com.cabinetMed.cabinetMedical.entities.Patient;
import com.cabinetMed.cabinetMedical.entities.TypeCouvertureMedicale;

public class PatientMapper {
    public static Patient toEntity(PatientCreateDto request, TypeCouvertureMedicale typeCouvertureMedicale){
        return Patient.builder()
                .nom(request.nom())
                .prenom(request.prenom())
                .adresse(request.adresse())
                .telephone(request.telephone())
                .email(request.email())
                .dateNaissance(request.dateNaissance())
                .groupeSanguin(request.groupeSanguin())
                .situationFamiliale(request.situationFamiliale())
                .numeroAssurance(request.numeroAssurance())
                .sexe(request.sexe())
                .profession(request.profession())
                .solde(request.solde())
                .cnie(request.cnie())
                .notes(request.notes())
                .antecedentFamiliaux(request.antecedentFamiliaux())
                .antecedentsChurirgicaux(request.antecedentsChurirgicaux())
                .antecedentsMedicaux(request.antecedentsMedicaux())
                .antecedentAutres(request.antecedentAutres())
                .typeCouvertureMedicale(typeCouvertureMedicale)
                .build();
    }

    public static PatientCreateDto fromEntity(Patient request){
        return PatientCreateDto.builder()
                .nom(request.getNom())
                .prenom(request.getPrenom())
                .adresse(request.getAdresse())
                .telephone(request.getTelephone())
                .email(request.getEmail())
                .dateNaissance(request.getDateNaissance())
                .groupeSanguin(request.getGroupeSanguin())
                .situationFamiliale(request.getSituationFamiliale())
                .numeroAssurance(request.getNumeroAssurance())
                .sexe(request.getSexe())
                .profession(request.getProfession())
                .solde(request.getSolde())
                .cnie(request.getCnie())
                .notes(request.getNotes())
                .antecedentFamiliaux(request.getAntecedentFamiliaux())
                .antecedentsChurirgicaux(request.getAntecedentsChurirgicaux())
                .antecedentsMedicaux(request.getAntecedentsMedicaux())
                .antecedentAutres(request.getAntecedentAutres())
                .typeCouvertureMedicaleId(request.getTypeCouvertureMedicale().getId())
                .build();
    }

    public static PatientResponseShortDto toResponseShort(Patient patient){
        return new PatientResponseShortDto(
                patient.getId(),
                patient.getNom(),
                patient.getPrenom(),
                patient.getAdresse(),
                patient.getTelephone(),
                patient.getEmail()
        );
    }
}