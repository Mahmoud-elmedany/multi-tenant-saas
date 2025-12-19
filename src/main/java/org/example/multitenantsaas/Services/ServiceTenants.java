package org.example.multitenantsaas.Services;
import org.example.multitenantsaas.Dto.Tenant.CreateTenantDto;
import org.example.multitenantsaas.Dto.Tenant.ResponceTenantDto;
import org.example.multitenantsaas.Entity.Tenant;
import org.example.multitenantsaas.Mapper.Tenant_Mapper;
import org.example.multitenantsaas.Repository.Databas.repoTenants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
@Service
public class ServiceTenants {
    @Autowired
    private repoTenants repoTenants;
    @Autowired
    private Tenant_Mapper tenant_mapper;

    public ResponceTenantDto addTenant(CreateTenantDto tenant)
    {
        Tenant t=new Tenant();
        t=tenant_mapper.DtotoTenant(tenant);
        t.setCreatedAt(LocalDateTime.now());
        repoTenants.save(t);
        return tenant_mapper.TenanttoDto(t);
    }
    public Tenant getTenantById(Integer id){
        return repoTenants.getTenantById(id);
    }
    public Tenant getTenantByname(String name){
        return repoTenants.getTenantByName(name);
    }
    public List<Tenant> findAllTenants()
    {
        return repoTenants.findAll();
    }
    public void deleteTenantById(Integer id)
    {
        repoTenants.deleteById(id);
    }
    public  Tenant saveTenant(Tenant project)
    {
        return repoTenants.save(project);
    }
    public   Tenant updateTenant(Tenant Tenant,Integer id)
    {
        return repoTenants.update(Tenant,id);
    }
}
