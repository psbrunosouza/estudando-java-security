package main.modules.company.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import main.modules.company.entities.CompanyEntity;
import main.modules.company.useCases.CreateCompanyUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/companies")
@RequiredArgsConstructor
public class CompanyController {

    private final CreateCompanyUseCase createCompanyUseCase;

    @PostMapping
    public ResponseEntity<CompanyEntity> create(@Valid @RequestBody CompanyEntity companyEntity) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.createCompanyUseCase.execute(companyEntity));
    }
}
