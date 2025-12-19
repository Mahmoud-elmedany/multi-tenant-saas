package org.example.multitenantsaas.Repository;

import org.example.multitenantsaas.Entity.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Tenantrepository extends JpaRepository<Tenant,Integer>{
Tenant findTenantByname(String username);
}
