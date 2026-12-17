
package com.devconnect.DevConnect.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperResponseDTO;
import com.devconnect.DevConnect.service.DeveloperService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/developers")
public class DeveloperController {

    private final DeveloperService developerService;

    public DeveloperController(DeveloperService developerService) {
        this.developerService = developerService;
    }

    // Get all developers
    @GetMapping
    public ResponseEntity<List<DeveloperResponseDTO>> getDevelopers() {

        List<DeveloperResponseDTO> developers =
                developerService.getAllDevelopers();

        return ResponseEntity.ok(developers);
    }

    // Get developer by ID
    @GetMapping("/{id}")
    public ResponseEntity<DeveloperResponseDTO> getDeveloperById(
            @PathVariable Long id) {

        DeveloperResponseDTO developer =
                developerService.getDeveloperById(id);

        return ResponseEntity.ok(developer);
    }

    // Search developers by skill
    @GetMapping("/search")
    public ResponseEntity<List<DeveloperResponseDTO>> getDeveloperBySkill(
            @RequestParam String skill) {

        List<DeveloperResponseDTO> developers =
                developerService.getDevelopersBySkill(skill);

        return ResponseEntity.ok(developers);
    }

    // Create developer
    @PostMapping
    public ResponseEntity<DeveloperResponseDTO> createDeveloper(
            @Valid @RequestBody CreateDeveloperRequestDTO requestDTO) {

        DeveloperResponseDTO response =
                developerService.createDeveloper(requestDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
