package com.cabinetMed.cabinetMedical.restControllers;

import com.cabinetMed.cabinetMedical.DTOs.LigneBilanDto;
import com.cabinetMed.cabinetMedical.entities.LigneBilan;
import com.cabinetMed.cabinetMedical.exception.GlobalResponse;
import com.cabinetMed.cabinetMedical.services.LigneBilanService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/lignes-bilans")
@RequiredArgsConstructor
public class LigneBilanController {

    private final LigneBilanService ligneBilanService;

    @PostMapping
    public ResponseEntity<LigneBilan> saveLigneBilan(@RequestBody LigneBilanDto ligneBilan) {
        return new ResponseEntity<>(ligneBilanService.saveLigneBilan(ligneBilan), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LigneBilan> updateLigneBilan(@RequestBody LigneBilanDto ligneBilan, @PathVariable Long id) {
        ligneBilanService.updateLigneBilan(ligneBilan,id);
        return new ResponseEntity<>( HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GlobalResponse<LigneBilan>> getLigneBilanById(@PathVariable Long id) {
        return new ResponseEntity<>(new GlobalResponse<>(ligneBilanService.getLigneBilanById(id)), HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<GlobalResponse<List<LigneBilan>>> getAllLigneBilans() {
        return new ResponseEntity<>(new GlobalResponse<>(ligneBilanService.LigneBilans()), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLigneBilan(@PathVariable Long id) {
        ligneBilanService.deleteLigneBilan(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}

