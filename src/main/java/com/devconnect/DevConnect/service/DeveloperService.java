
package com.devconnect.DevConnect.service;

import java.util.List;

import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperResponseDTO;

public interface DeveloperService {

    // Get all developers
    List<DeveloperResponseDTO> getAllDevelopers();

    // Get developer by ID
    DeveloperResponseDTO getDeveloperById(Long developerId);

    // Search developers by skill
    List<DeveloperResponseDTO> getDevelopersBySkill(String skill);

    // Create developer
    DeveloperResponseDTO createDeveloper(
            CreateDeveloperRequestDTO createDeveloperRequestDTO
    );
}
