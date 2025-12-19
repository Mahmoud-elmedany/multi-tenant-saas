package org.example.multitenantsaas.Dto.Task;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.example.multitenantsaas.Entity.Roles.TaskStatus;
import org.example.multitenantsaas.Entity.Roles.role;
@Setter
@Getter
public class UpdateTaskDto {
    @NotNull
    private String title;
    @NotNull
    private String description;
    @NotNull
    private TaskStatus status;

}
