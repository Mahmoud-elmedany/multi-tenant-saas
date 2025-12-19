package org.example.multitenantsaas.Dto.Task;

import lombok.Getter;
import lombok.Setter;
import org.example.multitenantsaas.Entity.Roles.TaskStatus;
import org.example.multitenantsaas.Entity.Roles.role;
@Setter
@Getter
public class ResponseTaskDto
{
    private Integer taskId;
    private String taskDescription;
    private TaskStatus taskStatus;
    private String title;
    private Integer tenantId;
    private Integer assigneeId;
    private Integer projectId;

}
