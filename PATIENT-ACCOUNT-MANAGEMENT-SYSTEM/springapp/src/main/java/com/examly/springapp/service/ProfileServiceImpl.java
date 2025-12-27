package com.examly.springapp.service;

import com.examly.springapp.model.Profile;
import com.examly.springapp.repository.ProfileRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProfileServiceImpl implements ProfileService {
    @Autowired
    private ProfileRepo profileRepo;

    @Override
    public Profile addProfile(Profile profile) {
        return profileRepo.save(profile);
    }

    @Override
    public List<Profile> getAllProfiles() {
        return profileRepo.findAll();
    }

    @Override
    public Page<Profile> getAllProfiles(Pageable pageable) {
        return profileRepo.findAll(pageable);
    }

    @Override
    public Profile getProfileById(Long id) {
        return profileRepo.findById(id).orElse(null);
    }

    @Override
    public Profile updateProfile(Long id, Profile profile) {
        if (profileRepo.existsById(id)) {
            profile.setId(id);
            return profileRepo.save(profile);
        }
        return null;
    }

    @Override
    public void deleteProfile(Long id) {
        profileRepo.deleteById(id);
    }

    @Override
    public List<Profile> getProfileByName(String name) {
        return profileRepo.findByName(name);
    }

    @Override
    public List<Profile> getProfilesByNameAndAddress(String name, String address) {
        return profileRepo.findByNameAndAddress(name, address);
    }
}