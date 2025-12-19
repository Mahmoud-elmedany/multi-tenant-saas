package org.example.multitenantsaas.Dto.Project;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ResponseProjectDto {
    private Integer id;
    private String projectname;
    private Integer tenantid;
    private Integer createdbyuserid;
}
