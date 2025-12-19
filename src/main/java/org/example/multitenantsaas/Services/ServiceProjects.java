package org.example.multitenantsaas.Services;

import org.example.multitenantsaas.Dto.Project.CreateProjectDto;
import org.example.multitenantsaas.Dto.Project.ResponseProjectDto;
import org.example.multitenantsaas.Entity.projects;
import org.example.multitenantsaas.Mapper.Project_Mapper;
import org.example.multitenantsaas.Repository.Databas.repoProjects;
import org.example.multitenantsaas.Security.CustomerUserDetials;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceProjects {
    @Autowired
    repoProjects  repoProjects;
    @Autowired
    Project_Mapper project_mapper;

    public projects getProjectById(Integer id){
        return repoProjects.getProjectById(id);
    }
    public projects getProjectByname(String name){
        return repoProjects.getProjectByName(name);
    }
    public List<projects> findAllProjects()
    {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        CustomerUserDetials userDetials = (CustomerUserDetials) authentication.getPrincipal();
        System.out.println(userDetials.getUsername());
        return repoProjects.findAll(userDetials.getUser().getTenant());
    }
    public void deleteProjectById(Integer id)
    {
        repoProjects.deleteById(id);
    }
    public  projects saveProject(projects project)
    {
        return repoProjects.save(project);
    }
    public   projects updateProject(projects project,Integer id)
    {
        return repoProjects.update(project,id);
    }

    public ResponseProjectDto addproject(CreateProjectDto createProjectDto) {
        System.out.println("dkfjidsjfidsjifjsdijfisdjfijdsijfidsj");
        projects project= project_mapper.DtotoProjects(createProjectDto);
        System.out.println(project.getProjectname());
        repoProjects.save(project);
        return project_mapper.ProjectttDto(project);

    }
}
