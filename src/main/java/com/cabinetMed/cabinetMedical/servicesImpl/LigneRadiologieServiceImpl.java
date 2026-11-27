package com.cabinetMed.cabinetMedical.servicesImpl;

import com.cabinetMed.cabinetMedical.entities.LigneRadiologie;
import com.cabinetMed.cabinetMedical.exception.CustomResponseException;
import com.cabinetMed.cabinetMedical.repositories.LigneRadiologieRepository;
import com.cabinetMed.cabinetMedical.services.LigneRadiologieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LigneRadiologieServiceImpl implements LigneRadiologieService {

    @Autowired
    private LigneRadiologieRepository ligneRadiologieRepository;

    @Override
    public LigneRadiologie saveLigneRadiologie(LigneRadiologie ligneRadiologie) {
        return ligneRadiologieRepository.save(ligneRadiologie);
    }

    @Override
    public LigneRadiologie updateLigneRadiologie(LigneRadiologie ligneRadiologie) {
        LigneRadiologie existing = getLigneRadiologieById(ligneRadiologie.getId());
        existing.setObservation(ligneRadiologie.getObservation());
        if (ligneRadiologie.getRadio() != null) {
            existing.setRadio(ligneRadiologie.getRadio());
        }
        return ligneRadiologieRepository.save(existing);
    }

    @Override
    public LigneRadiologie getLigneRadiologieById(Long id) {
        return ligneRadiologieRepository.findById(id)
                .orElseThrow(() -> CustomResponseException.ResourceNotFound("Ligne de radiologie avec l'id " + id + " introuvable"));
    }

    @Override
    public void deleteLigneRadiologie(Long id) {
        getLigneRadiologieById(id);
        ligneRadiologieRepository.deleteById(id);
    }

    @Override
    public List<LigneRadiologie> ligneRadiologies() {
        return ligneRadiologieRepository.findAll();
    }
}
