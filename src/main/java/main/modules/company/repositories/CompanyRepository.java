package main.modules.company.repositories;

import main.modules.company.entities.CompanyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CompanyRepository extends JpaRepository<CompanyEntity, UUID> {
    public Optional<CompanyEntity> findByUsernameOrEmail(String username, String email);
    public Optional<CompanyEntity> findByUsername(String username);
}
