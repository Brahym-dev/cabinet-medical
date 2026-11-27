package com.cabinetMed.cabinetMedical.restControllers;

import com.cabinetMed.cabinetMedical.DTOs.AnalyseDto;
import com.cabinetMed.cabinetMedical.entities.Analyse;
import com.cabinetMed.cabinetMedical.exception.GlobalResponse;
import com.cabinetMed.cabinetMedical.services.AnalyseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/analyses")
public class AnalyseController {

    private final AnalyseService analyseService;

    public AnalyseController(AnalyseService analyseService) {
        this.analyseService = analyseService;
    }

    @PostMapping()
    public ResponseEntity<Analyse> createAnalyse(@RequestBody @Valid AnalyseDto analyseDto){
        Analyse analyse= analyseService.saveAnalyse(analyseDto);
        return new ResponseEntity<>(analyse , HttpStatus.CREATED);
    }

    @PutMapping("/analyseId")
    public ResponseEntity<GlobalResponse<AnalyseDto>> updateAnalyse(
            @RequestBody @Valid AnalyseDto analyseDto ,
            @PathVariable Long analyseId){
        return new ResponseEntity<>(new GlobalResponse<>(analyseService.updateAnalyse(analyseDto,analyseId)),HttpStatus.OK);
    }

    @GetMapping("/{analyseId}")
    public ResponseEntity<GlobalResponse<AnalyseDto>>  getAnalyseById(@PathVariable Long analyseId){
        AnalyseDto  analyseDto= analyseService.getAnalyseById(analyseId);
        return new ResponseEntity<>(new GlobalResponse<>( analyseDto), HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<GlobalResponse<List<AnalyseDto>>> getAll(){
        return new ResponseEntity<>(new GlobalResponse<>(analyseService.getAllAnalyses()), HttpStatus.OK);
    }

    @DeleteMapping("/{analyseId}")
    public ResponseEntity<GlobalResponse> deleteAnalyse(@PathVariable Long analyseId){
        analyseService.deleteAnalyse(analyseId);
       return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
