package org.example.multitenantsaas.Repository.Databas;
import org.example.multitenantsaas.Entity.Tenant;
import org.example.multitenantsaas.Entity.Users;
import org.example.multitenantsaas.Entity.projects;
import org.example.multitenantsaas.Entity.tasks;
import org.example.multitenantsaas.Repository.Projectrepository;
import org.example.multitenantsaas.Repository.Userrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class repoProjects {
    @Autowired
    Projectrepository projectrepository;
    public projects getProjectById(Integer id){
        return projectrepository.findById(id).orElseThrow();
    }
    public projects getProjectByName(String name){return projectrepository.findByProjectname(name);}
    public List<projects> findAll(Tenant tenant){
        return projectrepository.findBytenant(tenant);
    }
    public void deleteById(Integer id){projectrepository.deleteById(id);}
    public projects save(projects user){return projectrepository.save(user);}
    public projects update(projects user,Integer id){
        projects u=projectrepository.findById(id).orElseThrow();
        u=user;
        return projectrepository.save(u);}

}
