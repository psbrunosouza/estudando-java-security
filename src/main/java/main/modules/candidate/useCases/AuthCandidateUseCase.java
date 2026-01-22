package main.modules.candidate.useCases;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import lombok.RequiredArgsConstructor;
import main.exceptions.CandidateNotFoundException;
import main.modules.candidate.dtos.AuthCandidateResponseDTO;
import main.modules.candidate.entities.CandidateEntity;
import main.modules.candidate.repositories.CandidateRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.naming.AuthenticationException;
import java.time.Duration;
import java.time.Instant;
import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthCandidateUseCase {

    @Value("${security.token.secret.candidate}")
    private String secretKey;

    private final CandidateRepository candidateRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthCandidateResponseDTO execute(CandidateEntity candidate) throws AuthenticationException {
        CandidateEntity candidateEntity = this.candidateRepository
                .findByUsername(candidate.getUsername())
                .orElseThrow(CandidateNotFoundException::new);


        boolean passwordMatches = this.passwordEncoder.matches(candidate.getPassword(), candidateEntity.getPassword());

        if (!passwordMatches) throw new AuthenticationException();

        Algorithm algorithm = Algorithm.HMAC256(secretKey);

        String token = JWT.create()
            .withIssuer("api_vagas")
            .withExpiresAt(Instant.now().plus(Duration.ofHours(2)))
            .withSubject(candidateEntity.getId().toString())
            .withClaim("roles", List.of("CANDIDATE"))
            .sign(algorithm);


        return AuthCandidateResponseDTO.builder().accessToken(token).build();
    }
}
