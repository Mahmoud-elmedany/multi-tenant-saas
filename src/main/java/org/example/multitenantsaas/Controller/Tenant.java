package org.example.multitenantsaas.Controller;

import org.example.multitenantsaas.Dto.Tenant.CreateTenantDto;
import org.example.multitenantsaas.Dto.Tenant.ResponceTenantDto;
import org.example.multitenantsaas.Services.ServiceTenants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class Tenant {
    @Autowired
    ServiceTenants serviceTenants;
  @PostMapping("/addtenant")
  public ResponceTenantDto addTenant(@RequestBody CreateTenantDto tenant){
     return serviceTenants.addTenant(tenant);}
  @GetMapping("/gatalltenant")
    public List<org.example.multitenantsaas.Entity.Tenant> getAllTenant(){
      return serviceTenants.findAllTenants();
  }



}
