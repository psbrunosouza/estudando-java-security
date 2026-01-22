package main.modules.job.controllers;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import main.modules.job.dtos.CreateJobDTO;
import main.modules.job.entities.JobEntity;
import main.modules.job.useCases.CreateJobUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/companies")
@RequiredArgsConstructor
public class JobController {

    private final CreateJobUseCase createJobUseCase;

    @PostMapping("/jobs")
    @PreAuthorize("hasRole('COMPANY')")
    public ResponseEntity<JobEntity> create(@Valid @RequestBody CreateJobDTO createJobDTO, HttpServletRequest request) {
        JobEntity jobEntity = JobEntity
                .builder()
                .description(createJobDTO.getDescription())
                .level(createJobDTO.getLevel())
                .benefits(createJobDTO.getBenefits())
                .companyId(UUID.fromString(request.getAttribute("companyId").toString()))
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(this.createJobUseCase.execute(jobEntity));
    }
}
