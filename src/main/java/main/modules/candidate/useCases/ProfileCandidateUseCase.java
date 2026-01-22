package main.modules.candidate.useCases;

import lombok.RequiredArgsConstructor;
import main.exceptions.CandidateNotFoundException;
import main.modules.candidate.dtos.ProfileCandidateResponseDTO;
import main.modules.candidate.entities.CandidateEntity;
import main.modules.candidate.repositories.CandidateRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProfileCandidateUseCase {

    private final CandidateRepository candidateRepository;

    public ProfileCandidateResponseDTO execute(UUID candidateId) {
        var candidate = this.candidateRepository.findById(candidateId).orElseThrow(CandidateNotFoundException::new);

        return ProfileCandidateResponseDTO.builder()
                .name(candidate.getName())
                .description(candidate.getDescription())
                .email(candidate.getEmail())
                .username(candidate.getUsername())
                .id(candidate.getId()).build();
    }
}
