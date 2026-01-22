package main.modules.candidate.controllers;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import main.modules.candidate.dtos.ProfileCandidateResponseDTO;
import main.modules.candidate.entities.CandidateEntity;
import main.modules.candidate.useCases.CreateCandidateUseCase;
import main.modules.candidate.useCases.ProfileCandidateUseCase;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/candidates")
@RequiredArgsConstructor
public class CandidateController {
    private final CreateCandidateUseCase createCandidateUseCase;
    private final ProfileCandidateUseCase profileCandidateUseCase;

    @PostMapping
    public ResponseEntity<CandidateEntity> create(@Valid @RequestBody CandidateEntity candidate) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.createCandidateUseCase.execute(candidate));
    }

    @GetMapping
    @PreAuthorize("hasRole('CANDIDATE')")
    public ResponseEntity<ProfileCandidateResponseDTO> find(HttpServletRequest request) {
        var candidateId = request.getAttribute("candidateId");

        var candidate = this.profileCandidateUseCase.execute(UUID.fromString(candidateId.toString()));

        return ResponseEntity.ok(candidate);
    }
}
