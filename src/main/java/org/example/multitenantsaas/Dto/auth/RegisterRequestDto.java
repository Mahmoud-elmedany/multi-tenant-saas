package org.example.multitenantsaas.Dto.auth;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.example.multitenantsaas.Entity.Roles.role;

@Setter
@Getter
public class RegisterRequestDto {
    @NotNull
    private String username;
    @NotNull
    private String password;

    private Integer tenantId;

    private role role;
}
