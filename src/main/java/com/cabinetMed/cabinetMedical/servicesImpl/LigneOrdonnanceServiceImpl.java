package com.cabinetMed.cabinetMedical.servicesImpl;

import com.cabinetMed.cabinetMedical.entities.LigneOrdonnance;
import com.cabinetMed.cabinetMedical.exception.CustomResponseException;
import com.cabinetMed.cabinetMedical.repositories.LigneOrdonnanceRepository;
import com.cabinetMed.cabinetMedical.services.LigneOrdonnanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
    @Service
    public class LigneOrdonnanceServiceImpl implements LigneOrdonnanceService {

        @Autowired
        private LigneOrdonnanceRepository ligneOrdonnanceRepository;

        @Override
        public LigneOrdonnance saveLigneOrdonnance(LigneOrdonnance ligneOrdonnance) {
            return ligneOrdonnanceRepository.save(ligneOrdonnance);
        }

        @Override
        public LigneOrdonnance updateLigneOrdonnance(LigneOrdonnance ligneOrdonnance) {
            LigneOrdonnance existing = getLigneOrdonnanceById(ligneOrdonnance.getId());
            existing.setDose(ligneOrdonnance.getDose());
            existing.setMomentPrise(ligneOrdonnance.getMomentPrise());
            existing.setNbreFois(ligneOrdonnance.getNbreFois());
            existing.setQuantite(ligneOrdonnance.getQuantite());
            existing.setDureeTraitement(ligneOrdonnance.getDureeTraitement());
            existing.setPosologie(ligneOrdonnance.getPosologie());
            if (ligneOrdonnance.getMedicament() != null) {
                existing.setMedicament(ligneOrdonnance.getMedicament());
            }
            return ligneOrdonnanceRepository.save(existing);
        }

        @Override
        public LigneOrdonnance getLigneOrdonnanceById(Long id) {
            return ligneOrdonnanceRepository.findById(id)
                    .orElseThrow(() -> CustomResponseException.ResourceNotFound("Ligne d'ordonnance avec l'id " + id + " introuvable"));
        }

        @Override
        public void deleteLigneOrdonnance(Long id) {
            getLigneOrdonnanceById(id);
            ligneOrdonnanceRepository.deleteById(id);
        }

        @Override
        public List<LigneOrdonnance> ligneOrdonnances() {
            return ligneOrdonnanceRepository.findAll();
        }
    }

