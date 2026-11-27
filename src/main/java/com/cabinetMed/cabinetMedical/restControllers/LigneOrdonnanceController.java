package com.cabinetMed.cabinetMedical.restControllers;

import com.cabinetMed.cabinetMedical.entities.LigneOrdonnance;
import com.cabinetMed.cabinetMedical.exception.GlobalResponse;
import com.cabinetMed.cabinetMedical.services.LigneOrdonnanceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/lignes-ordonnances")
public class LigneOrdonnanceController {

    private final LigneOrdonnanceService ligneOrdonnanceService;

    public LigneOrdonnanceController(LigneOrdonnanceService ligneOrdonnanceService) {
        this.ligneOrdonnanceService = ligneOrdonnanceService;
    }

    @PostMapping
    public ResponseEntity<LigneOrdonnance> saveLigneOrdonnance(@RequestBody @Valid LigneOrdonnance ligneOrdonnance) {
        return new ResponseEntity<>(ligneOrdonnanceService.saveLigneOrdonnance(ligneOrdonnance), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LigneOrdonnance> updateLigneOrdonnance(@RequestBody @Valid LigneOrdonnance ligneOrdonnance, @PathVariable Long id) {
        ligneOrdonnance.setId(id);
        return new ResponseEntity<>(ligneOrdonnanceService.updateLigneOrdonnance(ligneOrdonnance), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GlobalResponse<LigneOrdonnance>> getLigneOrdonnanceById(@PathVariable Long id) {
        return new ResponseEntity<>(new GlobalResponse<>(ligneOrdonnanceService.getLigneOrdonnanceById(id)), HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<GlobalResponse<List<LigneOrdonnance>>> getAllLigneOrdonnances() {
        return new ResponseEntity<>(new GlobalResponse<>(ligneOrdonnanceService.ligneOrdonnances()), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLigneOrdonnance(@PathVariable Long id) {
        ligneOrdonnanceService.deleteLigneOrdonnance(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}

