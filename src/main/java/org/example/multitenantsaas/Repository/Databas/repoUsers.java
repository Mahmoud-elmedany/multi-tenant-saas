package org.example.multitenantsaas.Repository.Databas;

import org.example.multitenantsaas.Dto.auth.UserResponseDto;
import org.example.multitenantsaas.Entity.Roles.role;
import org.example.multitenantsaas.Entity.Tenant;
import org.example.multitenantsaas.Entity.Users;
import org.example.multitenantsaas.Repository.Userrepository;
import org.hibernate.boot.internal.Abstract;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jmx.export.naming.IdentityNamingStrategy;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class repoUsers {
  @Autowired
    Userrepository userrepository;
  public Users getUserById(Integer id){
      return userrepository.findById(id).orElseThrow();
  }
  public Users getUserByName(String name){return userrepository.findByusername(name);}
  public List<Users> findAll(){
      return userrepository.findAll();
  }
  public void deleteById(Integer id){userrepository.deleteById(id);}
  public Users save(Users user){return userrepository.save(user);}

    public  List<Users> findBytenant(Tenant tenant){
        return userrepository.findBytenant(tenant);
    }

  public Users update(Users user,Integer id){
      Users u=userrepository.findById(id).orElseThrow();
      u=user;
      return userrepository.save(u);}
}
