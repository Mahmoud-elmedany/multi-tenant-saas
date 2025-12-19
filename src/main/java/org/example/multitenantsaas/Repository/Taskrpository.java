package org.example.multitenantsaas.Repository;

import org.example.multitenantsaas.Entity.Roles.TaskStatus;
import org.example.multitenantsaas.Entity.Tenant;
import org.example.multitenantsaas.Entity.Users;
import org.example.multitenantsaas.Entity.projects;
import org.example.multitenantsaas.Entity.tasks;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.scheduling.config.Task;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface  Taskrpository extends JpaRepository<tasks,Integer> {
    tasks findByTitle(String username);
    List<tasks> findBytenant(Tenant tasks);
    List<tasks> findByStatusAndTenant(TaskStatus status,Tenant tenant);
    List<tasks> findBystatus(TaskStatus status);
    List<tasks> findByassigned(Users assigned);

}
