package org.example.multitenantsaas.Repository;

import org.example.multitenantsaas.Entity.Tenant;
import org.example.multitenantsaas.Entity.Users;
import org.example.multitenantsaas.Entity.projects;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Projectrepository extends JpaRepository<projects,Integer> {

    projects findByProjectname(String name);
    List<projects> findBytenant(Tenant tenant);
    List<projects> findByusers(Users users);
}
