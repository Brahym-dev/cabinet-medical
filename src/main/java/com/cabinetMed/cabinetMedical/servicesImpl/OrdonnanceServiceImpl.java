package com.cabinetMed.cabinetMedical.servicesImpl;

import com.cabinetMed.cabinetMedical.entities.Consultation;
import com.cabinetMed.cabinetMedical.entities.Ordonnance;
import com.cabinetMed.cabinetMedical.exception.CustomResponseException;
import com.cabinetMed.cabinetMedical.repositories.ConsultationRepository;
import com.cabinetMed.cabinetMedical.repositories.OrdonnanceRepository;
import com.cabinetMed.cabinetMedical.services.OrdonnanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
@Service
public class OrdonnanceServiceImpl implements OrdonnanceService {

    @Autowired
    private OrdonnanceRepository ordonnanceRepository;

    @Autowired
    private ConsultationRepository consultationRepository;

    @Override
    public Ordonnance saveOrdonnance(Ordonnance ordonnance) {
        if (ordonnance.getDateOrdonnance() == null) {
            ordonnance.setDateOrdonnance(new Date());
        }
        return ordonnanceRepository.save(ordonnance);
    }

    @Override
    public Ordonnance saveOrdonnance(Ordonnance ordonnance, Long consultationId) {
        if (consultationId != null) {
            Consultation consultation = consultationRepository.findById(consultationId)
                    .orElseThrow(() -> CustomResponseException
                            .ResourceNotFound("Consultation avec l'id " + consultationId + " introuvable"));
            ordonnance.setConsultation(consultation);
        }
        return saveOrdonnance(ordonnance);
    }

    @Override
    public Ordonnance updateOrdonnance(Ordonnance ordonnance) {
        Ordonnance existing = getOrdonnanceById(ordonnance.getId());
        existing.setDateOrdonnance(ordonnance.getDateOrdonnance());
        existing.setHeureOrdonnance(ordonnance.getHeureOrdonnance());
        existing.setObservation(ordonnance.getObservation());
        return ordonnanceRepository.save(existing);
    }

    @Override
    public Ordonnance getOrdonnanceById(Long id) {
        return ordonnanceRepository.findById(id)
                .orElseThrow(
                        () -> CustomResponseException.ResourceNotFound("Ordonnance avec l'id " + id + " introuvable"));
    }

    @Override
    public void deleteOrdonnance(Long id) {
        getOrdonnanceById(id);
        ordonnanceRepository.deleteById(id);
    }

    @Override
    public List<Ordonnance> ordonnances() {
        return ordonnanceRepository.findAll();
    }

    @Override
    public List<Ordonnance> getOrdonnancesByConsultation(Long consultationId) {
        return ordonnanceRepository.findByConsultationId(consultationId);
    }
}
