package com.cabinetMed.cabinetMedical.restControllers;

import com.cabinetMed.cabinetMedical.DTOs.ConsultationCreateDto;
import com.cabinetMed.cabinetMedical.DTOs.ConsultationResponseDto;
import com.cabinetMed.cabinetMedical.entities.Consultation;
import com.cabinetMed.cabinetMedical.exception.GlobalResponse;
import com.cabinetMed.cabinetMedical.services.ConsultationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/consultations")
public class ConsultationController {
    private final ConsultationService consultationService;

    @PostMapping
    public ResponseEntity<GlobalResponse<ConsultationResponseDto>> create(@Valid @RequestBody ConsultationCreateDto request){
        return new ResponseEntity<>(new GlobalResponse<>(consultationService.create(request)), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GlobalResponse<Consultation>> getById(@PathVariable Long id){
        return new ResponseEntity<>(new GlobalResponse<>(consultationService.getById(id)),HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<GlobalResponse<List<ConsultationResponseDto>>> getAll(){
        return new ResponseEntity<>(new GlobalResponse<>(consultationService.getAll()),HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GlobalResponse<Consultation>> update(@PathVariable Long id, @RequestBody Consultation consultation){
        return new ResponseEntity<>(new GlobalResponse<>(consultationService.update(id, consultation)), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        consultationService.delete(id);
        return ResponseEntity.noContent().build();
    }


}
