package com.cabinetMed.cabinetMedical.services;

import com.cabinetMed.cabinetMedical.DTOs.AnalyseDto;
import com.cabinetMed.cabinetMedical.entities.Analyse;

import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface AnalyseService {

    Analyse saveAnalyse(AnalyseDto analyse);
    AnalyseDto updateAnalyse(AnalyseDto analyse, Long analyseId);
    AnalyseDto getAnalyseById(Long id);
    void deleteAnalyse(Long id);
    List<AnalyseDto> getAllAnalyses();

}
