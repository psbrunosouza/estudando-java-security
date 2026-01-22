package main.modules.company.useCases;

import lombok.RequiredArgsConstructor;
import main.exceptions.CompanyConflictException;
import main.modules.company.entities.CompanyEntity;
import main.modules.company.repositories.CompanyRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateCompanyUseCase {
    private final CompanyRepository companyRepository;
    private final PasswordEncoder passwordEncoder;

    public CompanyEntity execute(CompanyEntity company) {
        this.companyRepository.findByUsernameOrEmail(company.getUsername(), company.getEmail()).ifPresent(
            (c) -> {
                throw new CompanyConflictException();
            }
        );

        String password = passwordEncoder.encode(company.getPassword());
        company.setPassword(password);

        return this.companyRepository.save(company);
    }
}
