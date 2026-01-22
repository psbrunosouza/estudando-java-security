package main.modules.company.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import main.modules.company.dtos.AuthCompanyDTO;
import main.modules.company.dtos.AuthCompanyResponseDTO;
import main.modules.company.useCases.AuthCompanyUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.naming.AuthenticationException;

@RestController
@RequestMapping("/company")
@RequiredArgsConstructor
public class AuthCompanyController {

    private final AuthCompanyUseCase authCompanyUseCase;

    @PostMapping("/auth")
    public ResponseEntity<AuthCompanyResponseDTO> auth(@Valid @RequestBody AuthCompanyDTO authCompanyDTO) throws AuthenticationException {
        return ResponseEntity.ok(this.authCompanyUseCase.execute(authCompanyDTO));
    }
}
