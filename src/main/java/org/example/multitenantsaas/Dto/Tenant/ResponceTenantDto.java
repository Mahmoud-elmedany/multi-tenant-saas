package org.example.multitenantsaas.Dto.Tenant;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ResponceTenantDto {
    private Integer tenantId;
    private String tenantName;
    private LocalDateTime createTime;

}
