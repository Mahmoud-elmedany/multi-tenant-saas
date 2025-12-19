package org.example.multitenantsaas.Mapper;

import org.example.multitenantsaas.Dto.Project.CreateProjectDto;
import org.example.multitenantsaas.Dto.Project.ResponseProjectDto;
import org.example.multitenantsaas.Dto.Project.UpdateProjectDto;
import org.example.multitenantsaas.Dto.Task.ResponseTaskDto;
import org.example.multitenantsaas.Entity.Tenant;
import org.example.multitenantsaas.Entity.Users;
import org.example.multitenantsaas.Entity.projects;
import org.example.multitenantsaas.Repository.Projectrepository;
import org.example.multitenantsaas.Repository.Tenantrepository;
import org.example.multitenantsaas.Repository.Userrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class Project_Mapper {
    @Autowired
    Projectrepository projectrepository;
    @Autowired
    Userrepository userrepository;
    @Autowired
    Tenantrepository tenantrepository;
    public projects DtotoProjects(CreateProjectDto dto)
    {
        projects projects = new projects();
        System.out.println("projects"+projects.getProjectname());
        projects.setProjectname(dto.getProjectName());
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if(authentication.getAuthorities().stream().anyMatch(auth -> auth.getAuthority().equals("ROLE_SUPER_ADMIN"))){
            Tenant tenant = tenantrepository.findById(dto.getTenantId()).orElse(null);
            projects.setTenant(tenant);
        }
        else {
            Users user =userrepository.findByusername(authentication.getName());
            Tenant tenant =tenantrepository.findById(user.getTenant().getId()).orElseThrow();
            projects.setTenant(tenant);

        }
        Users user =userrepository.findByusername(authentication.getName());
        projects.setUsers(user);
        return projects;

    }
    public ResponseProjectDto ProjectttDto(projects projects)
    {
         ResponseProjectDto responseProjectDto= new ResponseProjectDto();
        responseProjectDto.setId(projects.getId());
        responseProjectDto.setProjectname(projects.getProjectname());
        responseProjectDto.setTenantid(projects.getTenant().getId());
        responseProjectDto.setCreatedbyuserid(projects.getUsers().getId());

        return responseProjectDto;

    }
    public projects  Dtotoprojectsupdates(UpdateProjectDto dto,projects projects)    {
        projects.setProjectname(dto.getProjectName());
        return projects;
    }
}
