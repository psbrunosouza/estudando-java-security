package main.modules.candidate.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import main.modules.candidate.dtos.AuthCandidateRequestDTO;
import main.modules.candidate.dtos.AuthCandidateResponseDTO;
import main.modules.candidate.entities.CandidateEntity;
import main.modules.candidate.useCases.AuthCandidateUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.naming.AuthenticationException;

@RestController
@RequestMapping("/candidate")
@RequiredArgsConstructor
public class AuthCandidateController {
    private final AuthCandidateUseCase authCandidateUseCase;

    @PostMapping("/auth")
    public ResponseEntity<AuthCandidateResponseDTO> auth(@Valid @RequestBody AuthCandidateRequestDTO authCandidateDTO) throws AuthenticationException {

        CandidateEntity entity = CandidateEntity.builder()
                .username(authCandidateDTO.username())
                .password(authCandidateDTO.password())
                .build();

        return ResponseEntity.ok(this.authCandidateUseCase.execute(entity));
    }
}
