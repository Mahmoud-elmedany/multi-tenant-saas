package org.example.multitenantsaas.Dto.Task;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.example.multitenantsaas.Entity.Roles.TaskStatus;
import org.example.multitenantsaas.Entity.Users;

import javax.swing.*;


@Setter
@Getter
public class CreateTaskDto {
    @NotNull
    @Size(min = 5, max = 20,message = "enter valid title")
    private String title;
    @NotNull
    @Size(min = 5, max = 20,message = "enter valid description")
    private String description;
    @NotNull
    @Size(min = 2, max = 20,message = "enter valid status")
    private TaskStatus status;
    @NotNull
    private Integer projectId;
    @NotNull
    private Integer users;
    @NotNull
    private Integer tenants;

}
