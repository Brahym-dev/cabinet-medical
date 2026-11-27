package com.cabinetMed.cabinetMedical.services;

import com.cabinetMed.cabinetMedical.DTOs.BilanDto;
import com.cabinetMed.cabinetMedical.entities.Bilan;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface BilanService {

    Bilan saveBilan(BilanDto bilanDto, Long patientId);
    Bilan updateBilan(BilanDto bilanDto, Long id);
    Bilan getBilanById(Long id);
    void deleteBilan(Long id);
    List<Bilan> bilans();
    List<Bilan> getBilansByPatient(Long patientId);
}

