    package org.example.multitenantsaas.Mapper;


    import org.example.multitenantsaas.Dto.Task.CreateTaskDto;
    import org.example.multitenantsaas.Dto.Task.ResponseTaskDto;
    import org.example.multitenantsaas.Dto.Task.UpdateTaskDto;
    import org.example.multitenantsaas.Entity.Tenant;
    import org.example.multitenantsaas.Entity.Users;
    import org.example.multitenantsaas.Entity.projects;
    import org.example.multitenantsaas.Entity.tasks;
    import org.example.multitenantsaas.ExceptionHandler.ResourceNotFoundException;
    import org.example.multitenantsaas.Repository.Projectrepository;
    import org.example.multitenantsaas.Repository.Taskrpository;
    import org.example.multitenantsaas.Repository.Tenantrepository;
    import org.example.multitenantsaas.Repository.Userrepository;
    import org.hibernate.boot.jaxb.hbm.spi.JaxbHbmMultiTenancyType;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.security.core.Authentication;
    import org.springframework.security.core.authority.SimpleGrantedAuthority;
    import org.springframework.security.core.context.SecurityContextHolder;
    import org.springframework.stereotype.Component;

    import java.util.ArrayList;
    import java.util.Arrays;
    import java.util.List;

    @Component
    public class Task_Mapper {
        @Autowired
        Taskrpository taskrpository;
        @Autowired
        Projectrepository projectrepository;
        @Autowired
        Tenantrepository tenantrepository;
        @Autowired
        Userrepository userrepository;

        public tasks DtotoTasks(CreateTaskDto dto) {
            tasks task = new tasks();
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            boolean isSuperAdmin = authentication.getAuthorities().stream()
                    .anyMatch(a -> a.getAuthority().equals("ROLE_SUPER_ADMIN"));

            if(isSuperAdmin){
                System.out.println("hero");
                Tenant tenant =tenantrepository.findById(dto.getTenants()).orElseThrow(() ->new ResourceNotFoundException("the Tenant not found"));
                List<projects> projects=projectrepository.findBytenant(tenant);
                if(projects.isEmpty()){
                    throw new ResourceNotFoundException("the projectid are  not found");
                }
                for(projects p:projects)
                {
                if(p.getId().equals(dto.getProjectId()))
                {
                    task.setTenant(tenant);
                    task.setProjects(p);
                }
                }
                if(task.getProjects()==null){
                    throw new ResourceNotFoundException("the projects are  not found");
                }
                List<Users> users=userrepository.findBytenant(tenant);
                for (Users user : users) {
                    if(user.getId().equals(dto.getUsers())){
                        task.setAssigned(user);
                    }
                }
            }
            else
            {
               Users users=userrepository.findByusername(authentication.getName());
               Tenant tenant=users.getTenant();
               task.setTenant(tenant);
                List<projects> projects=projectrepository.findBytenant(tenant);
                for(projects p:projects)
                {
                    if(p.getId().equals(dto.getProjectId()))
                    {

                        task.setProjects(p);
                    }

            }
                List<Users> userss=userrepository.findBytenant(tenant);
                for (Users user : userss) {
                    if(user.getId().equals(dto.getUsers())){
                        task.setAssigned(user);
                    }
                }
            }
            task.setDescription(dto.getDescription());
            task.setTitle(dto.getTitle());
            System.out.println(task.getProjects().getId());
            return task;
        }
        public ResponseTaskDto TaskstoDto(tasks task)
        {
            ResponseTaskDto taskdto = new ResponseTaskDto();
            taskdto.setTaskId(task.getId());
            taskdto.setTaskDescription(task.getDescription());
            taskdto.setTitle(task.getTitle());
            taskdto.setTaskStatus(task.getStatus());
            taskdto.setTenantId(task.getTenant().getId());
            System.out.println(task.getProjects().getId());
            taskdto.setProjectId(task.getProjects().getId());
            taskdto.setAssigneeId(task.getAssigned().getId());
            return taskdto;
        }

        public tasks DtotoTasksupdate(UpdateTaskDto taskdto,tasks task) {
            task.setDescription(taskdto.getDescription());
            task.setTitle(taskdto.getTitle());
            task.setStatus(taskdto.getStatus());
            return task;
        }
    }
