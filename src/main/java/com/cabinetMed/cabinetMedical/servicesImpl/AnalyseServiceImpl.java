package com.cabinetMed.cabinetMedical.servicesImpl;

import com.cabinetMed.cabinetMedical.DTOs.AnalyseDto;
import com.cabinetMed.cabinetMedical.entities.Analyse;
import com.cabinetMed.cabinetMedical.exception.CustomResponseException;
import com.cabinetMed.cabinetMedical.repositories.AnalyseRepository;
import com.cabinetMed.cabinetMedical.services.AnalyseService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
@Service
public class AnalyseServiceImpl implements AnalyseService {

    private final AnalyseRepository analyseRepository;

    public AnalyseServiceImpl(AnalyseRepository analyseRepository) {
        this.analyseRepository = analyseRepository;
    }

    @Override
    public Analyse saveAnalyse(AnalyseDto analyseDto) {
        Analyse analyse= AnalyseDto.entityFromDTO(analyseDto);
        return analyseRepository.save(analyse);
    }

    @Override
    public AnalyseDto updateAnalyse(AnalyseDto analyseDto, Long analyseId) {
        Analyse analyse=analyseRepository.findById(analyseId).orElseThrow(
                ()-> CustomResponseException.ResourceNotFound("Analyse with id "+ analyseId+" is not found !")
        );
        analyse=AnalyseDto.entityFromDTO(analyseDto);
        return AnalyseDto.entityToDto(  analyseRepository.save(analyse));
    }


    @Override
    public AnalyseDto getAnalyseById(Long id) {
        Analyse analyse=analyseRepository.findById(id).orElseThrow(
                ()->CustomResponseException.ResourceNotFound(
                        "Analyse with id "+ id +" not found"
                )
        );
        return AnalyseDto.entityToDto(analyse);
    }

    @Override
    public void deleteAnalyse(Long id) {
        Analyse analyse=analyseRepository.findById(id).orElseThrow(
                ()->CustomResponseException.ResourceNotFound(
                        "Analyse with id "+ id +" not found"
                )
        );
        analyseRepository.delete(analyse);
    }

    @Override
    public List<AnalyseDto> getAllAnalyses() {
        return analyseRepository.findAll().stream().map(AnalyseDto::entityToDto).toList();
    }


}
