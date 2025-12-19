package org.example.multitenantsaas.Dto.Project;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateProjectDto {

    @NotNull(message = "Project name cannot be null")
    @Size(min = 3, max = 50, message = "Project name must be between 3 and 50 characters")
    private String projectName;

    @NotNull(message = "Tenant ID is required")
    private Integer tenantId;

    @NotNull(message = "User ID is required")
    private Integer cryeatedbyuser;   // createdBy / assignedUser
}
