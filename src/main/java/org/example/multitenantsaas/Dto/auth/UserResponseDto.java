package org.example.multitenantsaas.Dto.auth;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;
import org.example.multitenantsaas.Entity.Roles.role;

@Setter
@Getter
public class UserResponseDto {
    private Integer id;
    private String token;
    private String username;
    @Enumerated(EnumType.STRING)
    private role roles;
    private Integer tenantId;
}
