package org.example.multitenantsaas.Services;
import org.example.multitenantsaas.Dto.Task.CreateTaskDto;
import org.example.multitenantsaas.Dto.Task.ResponseTaskDto;
import org.example.multitenantsaas.Dto.Tenant.CreateTenantDto;
import org.example.multitenantsaas.Entity.Roles.TaskStatus;
import org.example.multitenantsaas.Entity.Users;
import org.example.multitenantsaas.Entity.tasks;
import org.example.multitenantsaas.ExceptionHandler.ResourceNotFoundException;
import org.example.multitenantsaas.Mapper.Task_Mapper;
import org.example.multitenantsaas.Repository.Databas.repoTasks;
import org.example.multitenantsaas.Security.CustomerUserDetials;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
@Service
public class ServiceTasks {
    @Autowired
    Task_Mapper task_mapper;
    @Autowired
    private repoTasks repoTasks;

    public tasks getTaskById(Integer id){
        return repoTasks.getTaskById(id);
    }
    public tasks getTaskByname(String name){
        return repoTasks.getTaskByName(name);
    }
    public List<tasks> findAllTasks()
    {
        return repoTasks.findAll();
    }
    public void deleteTaskById(Integer id)
    {
        repoTasks.deleteById(id);
    }
    public  tasks saveTask(tasks project)
    {
        return repoTasks.save(project);
    }
    public  tasks updateTask(TaskStatus status,Integer id) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomerUserDetials customerUserDetials = (CustomerUserDetials) authentication.getPrincipal();
        if (authentication.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_SUPER_ADMIN"))) {
            return repoTasks.update(status, id);
        }
        else
        {
            tasks task1 =new tasks();
            List<tasks> list = repoTasks.findAllByTenantId(customerUserDetials.getUser().getTenant());
            for (tasks task : list) {
                if (id.equals(task.getId())) {
                    task.setStatus(status);
                    task1=repoTasks.save(task);
                                  }
            }
            return task1;
        }

    }
public List<tasks> gettasksforuser()
{
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    CustomerUserDetials customerUserDetials = (CustomerUserDetials) authentication.getPrincipal();
    return repoTasks.findByassigned(customerUserDetials.getUser());
}
    public ResponseTaskDto addtask(CreateTaskDto task) {
        tasks newtask =task_mapper.DtotoTasks(task);
        newtask.setStatus(TaskStatus.TODO);
        newtask.setCreatedAt(LocalDateTime.now());

        repoTasks.save(newtask);

        return task_mapper.TaskstoDto(newtask);
    }

    public List<tasks> gettallTask() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomerUserDetials customerUserDetials=(CustomerUserDetials) authentication.getPrincipal();
        if(authentication.getAuthorities().stream().anyMatch(a->a.getAuthority().equals("ROLE_SUPER_ADMIN"))){
            return repoTasks.findAll();
        }
        else {
            return repoTasks.findAllByTenantId(customerUserDetials.getUser().getTenant());
        }
    }
    public List<tasks> getAllTaskByStatus(TaskStatus status) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        CustomerUserDetials userDetails =
                (CustomerUserDetials) authentication.getPrincipal();

        boolean isSuperAdmin = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_SUPER_ADMIN"));

        List<tasks> tasks;

        if (isSuperAdmin) {
            tasks = repoTasks.getalltaskbystuats(status,userDetails.getUser().getTenant());
        } else {
            tasks = repoTasks.getalltaskbystuats(
                    status,
                    userDetails.getUser().getTenant()
            );
        }

        if (tasks.isEmpty()) {
            throw new ResourceNotFoundException("No tasks found");
        }

        return tasks;
    }

    public tasks settaskbyuser(TaskStatus status,Integer id) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomerUserDetials customerUserDetials = (CustomerUserDetials) authentication.getPrincipal();
        List<tasks> list = repoTasks.findByassigned(customerUserDetials.getUser());
        tasks task1 =new tasks();
        for (tasks task : list) {
            if(id.equals(task.getId())){
                task.setStatus(status);
                repoTasks.save(task);
                task1=repoTasks.save(task);
            }
        }
       return task1;
    }
}
