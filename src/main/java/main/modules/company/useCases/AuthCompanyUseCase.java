package main.modules.company.useCases;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import lombok.RequiredArgsConstructor;
import main.exceptions.CompanyNotFoundException;
import main.modules.company.dtos.AuthCompanyDTO;
import main.modules.company.dtos.AuthCompanyResponseDTO;
import main.modules.company.entities.CompanyEntity;
import main.modules.company.repositories.CompanyRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.naming.AuthenticationException;
import java.time.Duration;
import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthCompanyUseCase {

    @Value("${security.token.secret}")
    private String secretKey;

    private final CompanyRepository companyRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthCompanyResponseDTO execute(AuthCompanyDTO authCompanyDTO) throws AuthenticationException {
        CompanyEntity company = this.companyRepository
                .findByUsername(authCompanyDTO.getUsername())
                .orElseThrow(CompanyNotFoundException::new);

        boolean passwordMatches = this.passwordEncoder.matches(authCompanyDTO.getPassword(), company.getPassword());

        if (!passwordMatches) throw new AuthenticationException();

        Algorithm algorithm = Algorithm.HMAC256(secretKey);

        var token = JWT
            .create()
            .withIssuer("apivagas")
            .withExpiresAt(Instant.now().plus(Duration.ofHours(2)))
            .withClaim("roles", List.of("COMPANY"))
            .withSubject(company.getId().toString())
            .sign(algorithm);

        return AuthCompanyResponseDTO.builder()
                .accessToken(token).build();
    }
}
