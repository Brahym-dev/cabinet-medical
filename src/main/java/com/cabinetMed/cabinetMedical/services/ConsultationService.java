package com.cabinetMed.cabinetMedical.services;

import com.cabinetMed.cabinetMedical.DTOs.ConsultationCreateDto;
import com.cabinetMed.cabinetMedical.DTOs.ConsultationResponseDto;
import com.cabinetMed.cabinetMedical.entities.Consultation;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface ConsultationService {

    ConsultationResponseDto create(ConsultationCreateDto request);
    Consultation update(Long id, Consultation consultation);
    Consultation getById(Long id);
    List<ConsultationResponseDto> getAll();
    void delete(Long id);
}
