package com.examly.springapp.service;

import com.examly.springapp.model.Profile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface ProfileService {
    Profile addProfile(Profile profile);
    List<Profile> getAllProfiles();
    Page<Profile> getAllProfiles(Pageable pageable);
    Profile getProfileById(Long id);
    Profile updateProfile(Long id, Profile profile);
    void deleteProfile(Long id);
    
    // Modified to return List to pass Day 12 Test Cases
    List<Profile> getProfileByName(String name);
    List<Profile> getProfilesByNameAndAddress(String name, String address);
}