package org.example.multitenantsaas.Dto.Project;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class UpdateProjectDto
{
    @NotNull
    private String projectName;
}
