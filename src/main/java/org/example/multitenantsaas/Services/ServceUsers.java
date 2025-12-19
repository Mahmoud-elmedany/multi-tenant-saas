package org.example.multitenantsaas.Services;
import org.example.multitenantsaas.Dto.Task.CreateTaskDto;
import org.example.multitenantsaas.Dto.Task.ResponseTaskDto;
import org.example.multitenantsaas.Dto.Task.UpdateTaskDto;
import org.example.multitenantsaas.Dto.auth.LoginRequestDto;
import org.example.multitenantsaas.Dto.auth.RegisterRequestDto;
import org.example.multitenantsaas.Dto.auth.UserResponseDto;
import org.example.multitenantsaas.Entity.Roles.role;
import org.example.multitenantsaas.Entity.Tenant;
import org.example.multitenantsaas.Entity.Users;
import org.example.multitenantsaas.Entity.projects;
import org.example.multitenantsaas.Entity.tasks;
import org.example.multitenantsaas.Mapper.User_Mapper;
import org.example.multitenantsaas.Repository.Databas.repoTenants;
import org.example.multitenantsaas.Repository.Databas.repoUsers;
import org.example.multitenantsaas.Repository.Projectrepository;
import org.example.multitenantsaas.Repository.Taskrpository;
import org.example.multitenantsaas.Repository.Tenantrepository;
import org.example.multitenantsaas.Repository.Userrepository;
import org.example.multitenantsaas.Security.CustomerUserDetials;
import org.example.multitenantsaas.Security.JwtFilterServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
@Service
public class ServceUsers {
    @Autowired
    BCryptPasswordEncoder bCryptPasswordEncoder;
    @Autowired
    User_Mapper user_mapper;
    @Autowired
    AuthenticationManager authenticationManager;
    @Autowired
    JwtFilterServices jwtFilterServices;
    @Autowired
    private repoUsers repoUsers;
    @Autowired
    private repoTenants repoTenants;
  public   UserResponseDto  varifiy(LoginRequestDto user)
  {
        UsernamePasswordAuthenticationToken authenticationToken=new UsernamePasswordAuthenticationToken(
        user.getName(),user.getPassword());
        Authentication authentication=authenticationManager.authenticate(authenticationToken);
        if(authentication.isAuthenticated()){}
        Users users=repoUsers.getUserByName(user.getName());
        UserResponseDto userResponseDto=user_mapper.UsertoDto(users);
        String token=jwtFilterServices.generateToken(users);
        userResponseDto.setToken(token);
        return userResponseDto;
  }
  public UserResponseDto  register(RegisterRequestDto user)
  {
    Users newUser=new Users();
     newUser=user_mapper.DtotoUser(user);
     newUser.setRole(user.getRole());
     newUser.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
     Tenant newTenant=repoTenants.getTenantById(user.getTenantId());
     newUser.setTenant(newTenant);
     repoUsers.save(newUser);
     UserResponseDto userResponseDto=new UserResponseDto();
     userResponseDto=user_mapper.UsertoDto(newUser);
    return userResponseDto;
  }
  public UserResponseDto adduser(RegisterRequestDto user)
  {
      Users newUser=new Users();
      newUser=user_mapper.DtotoUser(user);
      newUser.setRole(role.USER);
      newUser.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
      Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
      CustomerUserDetials userDetials=(CustomerUserDetials) authentication.getPrincipal();
      newUser.setTenant(userDetials.getUser().getTenant());
      boolean issuperadmin=authentication.getAuthorities().stream().anyMatch(a->a.getAuthority().equals("ROLE_SUPER_ADMIN"));
      if(issuperadmin)
      {
       Tenant tenant=repoTenants.getTenantById(user.getTenantId());
        newUser.setTenant(tenant);
      }
      repoUsers.save(newUser);
      UserResponseDto userResponseDto=new UserResponseDto();
      userResponseDto=user_mapper.UsertoDto(newUser);
      return userResponseDto;
  }
    public List<Users> findAll() {
        return repoUsers.findAll();
    }
    public List<Users> finduserintenant() {
      Authentication authentication=SecurityContextHolder.getContext().getAuthentication();
      CustomerUserDetials user=(CustomerUserDetials) authentication.getPrincipal();

      return repoUsers.findBytenant(user.getUser().getTenant());
      //return repoUsers.findbyrol(role);
    }
    public Users getUserByName(String username) {
        return repoUsers.getUserByName(username);
    }
    public void save(Users user) {
        repoUsers.save(user);
    }
    public void delete(Integer id) {
        repoUsers.deleteById(id);
    }
    public Users Update(Users user,Integer id) {
        return repoUsers.update(user,id);
    }
    public Users getUserById(Integer id) {
        return repoUsers.getUserById(id);
    }


}
 /*   package org.example.multitenantsaas.Mapper;


    import org.example.multitenantsaas.Dto.Task.CreateTaskDto;
    import org.example.multitenantsaas.Dto.Task.ResponseTaskDto;
    import org.example.multitenantsaas.Dto.Task.UpdateTaskDto;
    import org.example.multitenantsaas.Entity.Tenant;
    import org.example.multitenantsaas.Entity.Users;
    import org.example.multitenantsaas.Entity.projects;
    import org.example.multitenantsaas.Entity.tasks;
    import org.example.multitenantsaas.Repository.Projectrepository;
    import org.example.multitenantsaas.Repository.Taskrpository;
    import org.example.multitenantsaas.Repository.Tenantrepository;
    import org.example.multitenantsaas.Repository.Userrepository;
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
        List aa= Arrays.asList(authentication.getAuthorities().toArray());

        System.out.println( aa.get(0));
        Users user = userrepository.findByusername(authentication.getName());
        List<projects> ownprojects=projectrepository.findByusers(user);

        Tenant tenant = new Tenant();
        for(int i=0;i<ownprojects.size();i++)
        {

            if (dto.getProjectId().equals(ownprojects.get(i).getId()))
            {
                task.setProjects(ownprojects.get(i));
                tenant=ownprojects.get(i).getTenant();
                task.setTenant(tenant);
            }


        }
        List<Users> userss=userrepository.findBytenant(user.getTenant());
        System.out.println(userss.size());
        for(int i=0;i<userss.size();i++)
        {
            if (dto.getUsers()==userss.get(i).getId())
            {
                task.setAssigned(userss.get(i));

            }

        }
        task.setDescription(dto.getDescription());
        task.setTitle(dto.getTitle());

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
        taskdto.setProjectId(task.getProjects().getId());
        taskdto.setAssigneeId(task.getAssigned().getId());
        return taskdto;
    }

    public tasks DtotoTasksupdate(UpdateTaskDto taskdto, tasks task) {
        task.setDescription(taskdto.getDescription());
        task.setTitle(taskdto.getTitle());
        task.setStatus(taskdto.getStatus());
        return task;
    }
}*/
