package com.cabinetMed.cabinetMedical.restControllers;

import com.cabinetMed.cabinetMedical.DTOs.BilanDto;
import com.cabinetMed.cabinetMedical.entities.Bilan;
import com.cabinetMed.cabinetMedical.exception.GlobalResponse;
import com.cabinetMed.cabinetMedical.services.BilanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController("/bilan")
public class BilanController {

    private final BilanService bilanService;

    public BilanController(BilanService bilanService) {
        this.bilanService = bilanService;
    }

    @PostMapping("/patient/{patientId}")
    public ResponseEntity<Bilan> saveBilan(@RequestBody BilanDto bilanDto, @PathVariable Long patientId) {
        return new ResponseEntity<>(bilanService.saveBilan(bilanDto, patientId), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Bilan> updateBilan(@RequestBody BilanDto bilanDto, @PathVariable Long id) {
        return new ResponseEntity<>(bilanService.updateBilan(bilanDto, id), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GlobalResponse<Bilan>> getBilanById(@PathVariable Long id) {
        return new ResponseEntity<>(new GlobalResponse<>(bilanService.getBilanById(id)), HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<GlobalResponse<List<Bilan>>> getAllBilans() {
        return new ResponseEntity<>(new GlobalResponse<>(bilanService.bilans()), HttpStatus.OK);
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<GlobalResponse<List<Bilan>>> getBilansByPatient(@PathVariable Long patientId) {
        return new ResponseEntity<>(new GlobalResponse<>(bilanService.getBilansByPatient(patientId)), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBilan(@PathVariable Long id) {
        bilanService.deleteBilan(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
