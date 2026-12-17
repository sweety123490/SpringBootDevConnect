
package com.devconnect.DevConnect.service.Impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperResponseDTO;
import com.devconnect.DevConnect.exception.ResourceNotFoundException;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.service.DeveloperService;

@Service
public class DeveloperServiceImpl implements DeveloperService {

    private final DeveloperRepository developerRepository;

    public DeveloperServiceImpl(DeveloperRepository developerRepository) {
        this.developerRepository = developerRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<DeveloperResponseDTO> getAllDevelopers() {

        return developerRepository.findAll()
                .stream()
                .map(DeveloperResponseDTO::from)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public DeveloperResponseDTO getDeveloperById(Long developerId) {

        Developer developer = developerRepository.findById(developerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Developer", "id", developerId
                ));

        return DeveloperResponseDTO.from(developer);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DeveloperResponseDTO> getDevelopersBySkill(String skill) {

        return developerRepository.getDeveloperBySkill(skill)
                .stream()
                .map(DeveloperResponseDTO::from)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public DeveloperResponseDTO createDeveloper(
            CreateDeveloperRequestDTO requestDTO) {

        if (developerRepository.existsByEmailOrPhoneNumber(
                requestDTO.getEmail(),
                requestDTO.getPhoneNumber())) {
            return null;
        }

        Developer developer = new Developer();

        developer.setName(requestDTO.getName());
        developer.setEmail(requestDTO.getEmail());
        developer.setPhoneNumber(requestDTO.getPhoneNumber());
        developer.setBio(requestDTO.getBio());
        developer.setLinkedInURL(requestDTO.getLinkedInUrl());
        developer.setGitHubURL(requestDTO.getGithubUrl());
        developer.setYearsOfExperience(requestDTO.getYearsOfExperience());

        Developer savedDeveloper = developerRepository.save(developer);

        return DeveloperResponseDTO.from(savedDeveloper);
    }
}
