package org.example.multitenantsaas.Controller;
import org.example.multitenantsaas.Dto.Project.CreateProjectDto;
import org.example.multitenantsaas.Dto.Project.ResponseProjectDto;
import org.example.multitenantsaas.Entity.projects;
import org.example.multitenantsaas.Services.ServiceProjects;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class Project {
    @Autowired
    ServiceProjects serviceProjects;

    @PostMapping("/addproject")
    public ResponseProjectDto addproject(@RequestBody CreateProjectDto createProjectDto) {
        return serviceProjects.addproject(createProjectDto);
    }

    @GetMapping("/getallprojecstintenant")
    public List<projects> getallprojectsintenant()
    {
        return serviceProjects.findAllProjects();
    }



}
