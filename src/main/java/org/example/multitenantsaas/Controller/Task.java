package org.example.multitenantsaas.Controller;
import org.example.multitenantsaas.Dto.Task.CreateTaskDto;
import org.example.multitenantsaas.Dto.Task.ResponseTaskDto;
import org.example.multitenantsaas.Entity.Roles.TaskStatus;
import org.example.multitenantsaas.Entity.tasks;
import org.example.multitenantsaas.Services.ServiceTasks;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
public class Task {
    @Autowired
    ServiceTasks serviceTasks;
   @PostMapping("/addtask")
    public ResponseTaskDto addTask(@RequestBody CreateTaskDto task){
       return serviceTasks.addtask(task);
   }
   @GetMapping("/getalltask")
    public List<tasks> getallTask(){

       return serviceTasks.gettallTask();
   }
   @GetMapping("/getalltaskbystatus")
    public List<tasks> getallTaskByStatus(@RequestParam TaskStatus status){
       return serviceTasks.getAllTaskByStatus(status);
   }
   @PostMapping("/setstatus")
    public  tasks setStatus(@RequestParam TaskStatus status,Integer id)
   {
       return serviceTasks.updateTask(status,id);
   }
   @GetMapping("/gattaskforuser")
    public List<tasks> gatTaskForUser(){

       return serviceTasks.gettasksforuser();
   }
   @PostMapping("/setstatusbyuser")
    public tasks setstatusbyuser(@RequestParam TaskStatus status,Integer id){
       return serviceTasks.settaskbyuser(status,id);
   }


}
