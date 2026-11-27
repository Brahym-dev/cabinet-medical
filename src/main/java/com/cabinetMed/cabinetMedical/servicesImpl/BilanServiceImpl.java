package com.cabinetMed.cabinetMedical.servicesImpl;

import com.cabinetMed.cabinetMedical.DTOs.BilanDto;
import com.cabinetMed.cabinetMedical.entities.Bilan;
import com.cabinetMed.cabinetMedical.entities.Patient;
import com.cabinetMed.cabinetMedical.exception.CustomResponseException;
import com.cabinetMed.cabinetMedical.repositories.BilanRepository;
import com.cabinetMed.cabinetMedical.repositories.PatientRepository;
import com.cabinetMed.cabinetMedical.services.BilanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class BilanServiceImpl implements BilanService {


    @Autowired
    private BilanRepository bilanRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Override
    public Bilan saveBilan(BilanDto bilanDto, Long patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> CustomResponseException.ResourceNotFound(
                        "Patient avec l'id " + patientId + " introuvable"));
        Bilan bilan = BilanDto.dtoToEntity(bilanDto);
        bilan.setPatient(patient);
        return bilanRepository.save(bilan);
    }

    @Override
    public Bilan updateBilan(BilanDto bilanDto, Long id) {
        Bilan existing = getBilanById(id);
        Bilan updated = BilanDto.dtoToEntity(bilanDto);
        updated.setId(existing.getId());
        updated.setPatient(existing.getPatient());
        return bilanRepository.save(updated);
    }

    @Override
    public Bilan getBilanById(Long id) {
        return bilanRepository.findById(id)
                .orElseThrow(() -> CustomResponseException.ResourceNotFound(
                        "Bilan avec l'id " + id + " introuvable"));
    }

    @Override
    public void deleteBilan(Long id) {
        getBilanById(id);
        bilanRepository.deleteById(id);
    }

    @Override
    public List<Bilan> bilans() {
        return bilanRepository.findAll();
    }

    @Override
    public List<Bilan> getBilansByPatient(Long patientId) {
        return bilanRepository.findByPatientId(patientId);
    }
}
