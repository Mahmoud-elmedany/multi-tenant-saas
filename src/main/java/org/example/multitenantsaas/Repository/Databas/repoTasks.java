package org.example.multitenantsaas.Repository.Databas;

import org.example.multitenantsaas.Entity.Roles.TaskStatus;
import org.example.multitenantsaas.Entity.Tenant;
import org.example.multitenantsaas.Entity.Users;
import org.example.multitenantsaas.Entity.tasks;
import org.example.multitenantsaas.ExceptionHandler.ResourceNotFoundException;
import org.example.multitenantsaas.Repository.Taskrpository;
import org.example.multitenantsaas.Repository.Userrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class repoTasks {
    @Autowired
    Taskrpository taskrpository;
    public tasks getTaskById(Integer id){
        return taskrpository.findById(id).orElseThrow(()->new ResourceNotFoundException("Task not found"));
    }
    public tasks getTaskByName(String name){return taskrpository.findByTitle(name);
    }
    public List<tasks> findAll(){
        return taskrpository.findAll();
    }
    public List<tasks> findByassigned(Users assigned){
        return taskrpository.findByassigned(assigned);
    }
    public List<tasks> findAllByTenantId(Tenant tenant){
        return taskrpository.findBytenant(tenant);
    }
    public void deleteById(Integer id){taskrpository.deleteById(id);}
    public tasks save(tasks user){return taskrpository.save(user);}
    public tasks update(TaskStatus status,Integer id){
        tasks u=taskrpository.findById(id).orElseThrow();
       u.setStatus(status);
        return taskrpository.save(u);}

    public List<tasks> findbystatus(TaskStatus status){
        return taskrpository.findBystatus(status);
    }
    public List<tasks> getalltaskbystuats(TaskStatus status,Tenant tenant) {
        return taskrpository.findByStatusAndTenant(status,tenant);
    }
}
