package org.example.multitenantsaas.Mapper;

import org.example.multitenantsaas.Dto.Tenant.CreateTenantDto;
import org.example.multitenantsaas.Dto.Tenant.ResponceTenantDto;
import org.example.multitenantsaas.Entity.Tenant;
import org.springframework.stereotype.Component;

@Component
public class Tenant_Mapper {

    public Tenant DtotoTenant(CreateTenantDto tenantDto){
        Tenant tenant = new Tenant();
        tenant.setName(tenantDto.getName());
        return tenant;

    }
    public ResponceTenantDto TenanttoDto(Tenant tenant){
        ResponceTenantDto tenantDto = new ResponceTenantDto();
        tenantDto.setTenantId(tenant.getId());
        tenantDto.setTenantName(tenant.getName());
        tenantDto.setCreateTime(tenant.getCreatedAt());
        return tenantDto;

    }
}
