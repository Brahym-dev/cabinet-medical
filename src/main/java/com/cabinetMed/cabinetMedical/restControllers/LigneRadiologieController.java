package com.cabinetMed.cabinetMedical.restControllers;

import com.cabinetMed.cabinetMedical.entities.LigneRadiologie;
import com.cabinetMed.cabinetMedical.exception.GlobalResponse;
import com.cabinetMed.cabinetMedical.services.LigneRadiologieService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lignes-radiologies")
@RequiredArgsConstructor
public class LigneRadiologieController {

    private final LigneRadiologieService ligneRadiologieService;

    @PostMapping
    public ResponseEntity<LigneRadiologie> saveLigneRadiologie(@RequestBody LigneRadiologie ligneRadiologie) {
        return new ResponseEntity<>(ligneRadiologieService.saveLigneRadiologie(ligneRadiologie), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LigneRadiologie> updateLigneRadiologie(@RequestBody LigneRadiologie ligneRadiologie, @PathVariable Long id) {
        ligneRadiologie.setId(id);
        return new ResponseEntity<>(ligneRadiologieService.updateLigneRadiologie(ligneRadiologie), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GlobalResponse<LigneRadiologie>> getLigneRadiologieById(@PathVariable Long id) {
        return new ResponseEntity<>(new GlobalResponse<>(ligneRadiologieService.getLigneRadiologieById(id)), HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<GlobalResponse<List<LigneRadiologie>>> getAllLigneRadiologies() {
        return new ResponseEntity<>(new GlobalResponse<>(ligneRadiologieService.ligneRadiologies()), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLigneRadiologie(@PathVariable Long id) {
        ligneRadiologieService.deleteLigneRadiologie(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
