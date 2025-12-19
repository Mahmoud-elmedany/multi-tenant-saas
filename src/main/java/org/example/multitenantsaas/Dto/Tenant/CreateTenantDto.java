package org.example.multitenantsaas.Dto.Tenant;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateTenantDto
{
    @NotNull
    @Size(min=5,max=20)
    private String name;
}