package org.example.multitenantsaas.Repository;

import org.example.multitenantsaas.Entity.Roles.role;
import org.example.multitenantsaas.Entity.Tenant;
import org.example.multitenantsaas.Entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Userrepository extends JpaRepository<Users,Integer> {
    List<Users> findBytenant(Tenant tenant);
   Users findByusername(String username);
   List<Users> findByrole(role role);
}
