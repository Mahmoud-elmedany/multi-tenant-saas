package org.example.multitenantsaas.Controller;
import org.example.multitenantsaas.Dto.auth.LoginRequestDto;
import org.example.multitenantsaas.Dto.auth.RegisterRequestDto;
import org.example.multitenantsaas.Dto.auth.UserResponseDto;
import org.example.multitenantsaas.Entity.Roles.role;
import org.example.multitenantsaas.Entity.Users;
import org.example.multitenantsaas.Services.ServceUsers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class auth
{
    @Autowired
    ServceUsers servceUsers;
    @PostMapping("/login")
    public UserResponseDto login(@RequestBody LoginRequestDto loginRequestDto)
    {
        return servceUsers.varifiy(loginRequestDto);
    }
    @PostMapping("/register")
    public UserResponseDto register(@RequestBody RegisterRequestDto registerRequestDto)
    {
        return servceUsers.register(registerRequestDto);
    }
    @PostMapping("/adduser")
    public UserResponseDto adduser(@RequestBody RegisterRequestDto registerRequestDto){
       return servceUsers.adduser(registerRequestDto);
    }
    @GetMapping("/getalluser")
    public List<Users> getalluser()
    {

        return servceUsers.findAll();
    }
    @GetMapping("/getalluserintenant")
    public List<Users> getalladmin()
    {
        return servceUsers.finduserintenant();
    }
/*    @GetMapping
    public List<Users> getalluserintenant(@Param("i"))
    {
        return servceUsers.findAll();
    }*/

}
