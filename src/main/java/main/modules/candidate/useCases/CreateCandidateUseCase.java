package main.modules.candidate.useCases;

import lombok.RequiredArgsConstructor;
import main.exceptions.UserConflictException;
import main.modules.candidate.entities.CandidateEntity;
import main.modules.candidate.repositories.CandidateRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateCandidateUseCase {
    private final CandidateRepository candidateRepository;
    private final PasswordEncoder passwordEncoder;

    public CandidateEntity execute(CandidateEntity candidate) {
        candidateRepository.findByEmail(candidate.getEmail()).ifPresent(u -> {throw new UserConflictException();});

        String password = passwordEncoder.encode(candidate.getPassword());
        candidate.setPassword(password);

        return this.candidateRepository.save(candidate);
    }
}
