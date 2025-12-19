package org.example.multitenantsaas.Repository.Databas;

import org.example.multitenantsaas.Entity.Tenant;
import org.example.multitenantsaas.Entity.Users;
import org.example.multitenantsaas.Repository.Tenantrepository;
import org.example.multitenantsaas.Repository.Userrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class repoTenants {
    @Autowired
    Tenantrepository tenantrepository;
    public Tenant getTenantById(Integer id){
        return tenantrepository.findById(id).orElseThrow();
    }
    public Tenant getTenantByName(String name){return tenantrepository.findTenantByname(name);}
    public List<Tenant> findAll(){
        return tenantrepository.findAll();
    }
    public void deleteById(Integer id){tenantrepository.deleteById(id);}
    public Tenant save(Tenant Tenant){return tenantrepository.save(Tenant);}
    public Tenant update(Tenant user,Integer id){
        Tenant u=tenantrepository.findById(id).orElseThrow();
        u=user;
        return tenantrepository.save(u);}
}
