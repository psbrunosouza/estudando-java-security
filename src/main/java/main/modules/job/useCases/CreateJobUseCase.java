package main.modules.job.useCases;

import lombok.RequiredArgsConstructor;
import main.modules.job.entities.JobEntity;
import main.modules.job.repositories.JobRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateJobUseCase {
    private final JobRepository jobRepository;

    public JobEntity execute(JobEntity jobEntity) {
        return this.jobRepository.save(jobEntity);
    }
}
