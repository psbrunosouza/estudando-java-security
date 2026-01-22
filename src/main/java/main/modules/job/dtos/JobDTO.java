package main.modules.job.dtos;

import lombok.Data;

import java.util.UUID;

@Data
public class JobDTO {
    private String description;
    private String benefits;
    private String level;
    private UUID companyId;
}
