package com.cabinetMed.cabinetMedical.DTOs;

import com.cabinetMed.cabinetMedical.entities.Bilan;
import com.cabinetMed.cabinetMedical.mapper.PatientMapper;
import lombok.*;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
public class BilanDto {
    private Long id;
    private Date dateBilan;
    private String observation;
    private PatientCreateDto patientDto;


    private List<LigneBilanDto> ligneBilanDtos;

    public static BilanDto EntityToDto(Bilan bilan){
        if (bilan==null) return null;
        BilanDto bilanDto= new BilanDto();
        bilanDto.setId(bilan.getId());
        bilanDto.setDateBilan(bilan.getDateBilan());
        if (bilan.getPatient()!=null){
            bilanDto.setPatientDto(PatientMapper.fromEntity(bilan.getPatient()));
        }
        if (bilan.getLigneBilans()!=null){
            bilanDto.setLigneBilanDtos(bilan.getLigneBilans()
                    .stream()
                    .map(LigneBilanDto::fromEntity)
                    .collect(Collectors.toList()));
        }

        return bilanDto;
    }

    public static Bilan dtoToEntity( BilanDto dto) {
        if (dto == null) return null;
        Bilan bilan = new Bilan();
        bilan.setId(dto.getId());
        bilan.setDateBilan(dto.getDateBilan());
        bilan.setObservation(dto.getObservation());
        if (dto.getPatientDto() != null) {
            bilan.setPatient(PatientMapper.toEntity(dto.getPatientDto(),null));
        }
        if (dto.getLigneBilanDtos() != null) {
            bilan.setLigneBilans(dto.getLigneBilanDtos()
                    .stream()
                    .map(LigneBilanDto::toEntity)
                    .collect(Collectors.toList()));
        }
        return bilan;
    }
}
