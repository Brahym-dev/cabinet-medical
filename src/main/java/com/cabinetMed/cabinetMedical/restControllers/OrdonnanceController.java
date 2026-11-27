package com.cabinetMed.cabinetMedical.restControllers;

import com.cabinetMed.cabinetMedical.DTOs.OrdonnanceDto;
import com.cabinetMed.cabinetMedical.entities.Ordonnance;
import com.cabinetMed.cabinetMedical.exception.GlobalResponse;
import com.cabinetMed.cabinetMedical.services.OrdonnanceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/ordonnances")
public class OrdonnanceController {

    private final OrdonnanceService ordonnanceService;

    public OrdonnanceController(OrdonnanceService ordonnanceService) {
        this.ordonnanceService = ordonnanceService;
    }

    @PostMapping
    public ResponseEntity<OrdonnanceDto> saveOrdonnance(@RequestBody @Valid OrdonnanceDto dto) {
        Ordonnance entity = OrdonnanceDto.toEntity(dto);
        Ordonnance saved = dto.getConsultationId() != null
                ? ordonnanceService.saveOrdonnance(entity, dto.getConsultationId())
                : ordonnanceService.saveOrdonnance(entity);
        return new ResponseEntity<>(OrdonnanceDto.fromEntity(saved), HttpStatus.CREATED);
    }

    @PostMapping("/consultation/{consultationId}")
    public ResponseEntity<OrdonnanceDto> saveOrdonnanceForConsultation(@RequestBody OrdonnanceDto dto, @PathVariable Long consultationId) {
        Ordonnance saved = ordonnanceService.saveOrdonnance(OrdonnanceDto.toEntity(dto), consultationId);
        return new ResponseEntity<>(OrdonnanceDto.fromEntity(saved), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrdonnanceDto> updateOrdonnance(@RequestBody OrdonnanceDto dto, @PathVariable Long id) {
        Ordonnance entity = OrdonnanceDto.toEntity(dto);
        entity.setId(id);
        Ordonnance updated = ordonnanceService.updateOrdonnance(entity);
        return new ResponseEntity<>(OrdonnanceDto.fromEntity(updated), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GlobalResponse<OrdonnanceDto>> getOrdonnanceById(@PathVariable Long id) {
        Ordonnance ord = ordonnanceService.getOrdonnanceById(id);
        return new ResponseEntity<>(new GlobalResponse<>(OrdonnanceDto.fromEntity(ord)), HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<GlobalResponse<List<OrdonnanceDto>>> getAllOrdonnances() {
        List<OrdonnanceDto> list = ordonnanceService.ordonnances().stream()
                .map(OrdonnanceDto::fromEntity)
                .toList();
        return new ResponseEntity<>(new GlobalResponse<>(list), HttpStatus.OK);
    }

    @GetMapping("/consultation/{consultationId}")
    public ResponseEntity<GlobalResponse<List<OrdonnanceDto>>> getOrdonnancesByConsultation(@PathVariable Long consultationId) {
        List<OrdonnanceDto> list = ordonnanceService.getOrdonnancesByConsultation(consultationId).stream()
                .map(OrdonnanceDto::fromEntity)
                .toList();
        return new ResponseEntity<>(new GlobalResponse<>(list), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrdonnance(@PathVariable Long id) {
        ordonnanceService.deleteOrdonnance(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
