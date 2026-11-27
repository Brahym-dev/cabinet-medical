package com.cabinetMed.cabinetMedical.servicesImpl;

import com.cabinetMed.cabinetMedical.DTOs.LigneBilanDto;
import com.cabinetMed.cabinetMedical.entities.LigneBilan;
import com.cabinetMed.cabinetMedical.exception.CustomResponseException;
import com.cabinetMed.cabinetMedical.repositories.LigneBilanRepository;
import com.cabinetMed.cabinetMedical.services.LigneBilanService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class LigneBilanServiceImpl implements LigneBilanService {

    private final LigneBilanRepository ligneBilanRepository;

    public LigneBilanServiceImpl(LigneBilanRepository ligneBilanRepositorym) {
        this.ligneBilanRepository = ligneBilanRepositorym;
    }

    @Override
    public LigneBilan saveLigneBilan(LigneBilanDto LigneBilanDto) {
        LigneBilan ligneBilan= LigneBilanDto.toEntity(LigneBilanDto);
        return ligneBilanRepository.save(ligneBilan);
    }

    @Override
    public LigneBilan updateLigneBilan(LigneBilanDto LigneBilanDto, long ligneBilanID) {
        LigneBilan ligneBilan= ligneBilanRepository.findById(ligneBilanID).orElseThrow(
                ()-> CustomResponseException.ResourceNotFound("the Ligne bilan with id "+ ligneBilanID+" not found")
        );
        LigneBilan ligneBilan1= LigneBilanDto.toEntity(LigneBilanDto);
        return ligneBilanRepository.save(ligneBilan1);
    }

    @Override
    public LigneBilan getLigneBilanById(Long ligneBilanID) {
        return ligneBilanRepository.findById(ligneBilanID).orElseThrow(
                ()-> CustomResponseException.ResourceNotFound("the Ligne bilan with id "+ ligneBilanID+" not found")
        );
    }

    @Override
    public void deleteLigneBilan(Long ligneBilanID) {
        LigneBilan ligneBilan= ligneBilanRepository.findById(ligneBilanID).orElseThrow(
                ()-> CustomResponseException.ResourceNotFound("the Ligne bilan with id "+ ligneBilanID+" not found")
        );
        ligneBilanRepository.delete(ligneBilan);
    }

    @Override
    public List<LigneBilan> LigneBilans() {
        return ligneBilanRepository.findAll();
    }
}
