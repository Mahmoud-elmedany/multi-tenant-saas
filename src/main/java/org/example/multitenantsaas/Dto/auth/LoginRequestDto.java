package org.example.multitenantsaas.Dto.auth;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.example.multitenantsaas.Entity.Roles.role;
@Setter
@Getter
public class LoginRequestDto {

    @NotNull
    private String name;
    @NotNull
    private String password;
}
