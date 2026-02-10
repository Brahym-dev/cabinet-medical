package com.cabinetMed.cabinetMedical.servicesImpl;

import com.cabinetMed.cabinetMedical.DTOs.ConsultationCreateDto;
import com.cabinetMed.cabinetMedical.DTOs.ConsultationResponseDto;
import com.cabinetMed.cabinetMedical.entities.*;
import com.cabinetMed.cabinetMedical.exception.CustomResponseException;
import com.cabinetMed.cabinetMedical.mapper.ConsultationMapper;
import com.cabinetMed.cabinetMedical.repositories.ConsultationRepository;
import com.cabinetMed.cabinetMedical.repositories.MotifConsultationRepository;
import com.cabinetMed.cabinetMedical.repositories.PatientRepository;
import com.cabinetMed.cabinetMedical.services.ConsultationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ConsultationServiceImpl implements ConsultationService {

    private final ConsultationRepository consultationRepository;
    private final PatientRepository patientRepository;
    private final MotifConsultationRepository motifConsultationRepository;


    @Override
    public ConsultationResponseDto create(ConsultationCreateDto request) {
        Patient patient = patientRepository.findById(request.patientId())
                .orElseThrow(()-> CustomResponseException.ResourceNotFound("Patient avec id : " + request.patientId() + " est introuvable"));

        MotifConsultation motifConsultation = motifConsultationRepository.findById(request.motifConsultationId())
                .orElseThrow(()-> CustomResponseException.ResourceNotFound("MotifConsultation avec id : " + request.motifConsultationId() + " est introuvable"));

        Consultation consultation = ConsultationMapper.toEntity(request);
        consultation.setPatient(patient);
        consultation.setMotifConsultation(motifConsultation);
        return ConsultationMapper.toResponse(consultationRepository.save(consultation));
    }

    @Override
    public Consultation update(Long id, Consultation request) {
        Consultation consultation = consultationRepository.findById(id)
                .orElseThrow(()-> CustomResponseException.ResourceNotFound("Consultation avec id " + id + "est introuvable"));

        Patient patient = patientRepository.findById(request.getPatient().getId())
                .orElseThrow(()-> CustomResponseException.ResourceNotFound("Patient avec id : " + request.getPatient().getId() + " est introuvable"));

        MotifConsultation motifConsultation = motifConsultationRepository.findById(request.getMotifConsultation().getId())
                .orElseThrow(()-> CustomResponseException.ResourceNotFound("MotifConsultation avec id : " + request.getMotifConsultation().getId() + " est introuvable"));

        //Mise à jour des champs
        consultation.setPatient(patient);
        consultation.setMotifConsultation(motifConsultation);
        return consultationRepository.save(consultation);
    }

    @Override
    public Consultation getById(Long id) {
        return consultationRepository.findById(id)
                .orElseThrow(()-> CustomResponseException.ResourceNotFound("Consultation avec id " + id + "est introuvable"));
    }

    @Override
    public List<ConsultationResponseDto> getAll() {

        return consultationRepository.findAll()
                .stream()
                .map(ConsultationMapper::toResponse)
                .toList();
    }

    @Override
    public void delete(Long id) {
        Optional<Consultation> consultation = consultationRepository.findById(id) ;
        consultation.ifPresent(value -> consultationRepository.deleteById(value.getId()));
    }

}
