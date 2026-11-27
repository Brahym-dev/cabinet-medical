package com.cabinetMed.cabinetMedical.servicesImpl;

import com.cabinetMed.cabinetMedical.entities.Profile;
import com.cabinetMed.cabinetMedical.exception.CustomResponseException;
import com.cabinetMed.cabinetMedical.repositories.ProfileRepository;
import com.cabinetMed.cabinetMedical.services.ProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ProfileServiceImpl implements ProfileService {

    @Autowired
    private ProfileRepository profileRepository;

    @Override
    public Profile saveProfile(Profile profile) {
        return profileRepository.save(profile);
    }

    @Override
    public Profile updateProfile(Profile profile) {
        Profile existing = getProfileById(profile.getId());
        existing.setDesignation(profile.getDesignation());
        return profileRepository.save(existing);
    }

    @Override
    public Profile getProfileById(Long id) {
        return profileRepository.findById(id)
                .orElseThrow(() -> CustomResponseException.ResourceNotFound("Profil avec l'id " + id + " introuvable"));
    }

    @Override
    public void deleteProfile(Long id) {
        getProfileById(id);
        profileRepository.deleteById(id);
    }

    @Override
    public List<Profile> profiles() {
        return profileRepository.findAll();
    }
}
