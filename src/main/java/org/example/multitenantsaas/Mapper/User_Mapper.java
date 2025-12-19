package org.example.multitenantsaas.Mapper;

import org.example.multitenantsaas.Dto.auth.RegisterRequestDto;
import org.example.multitenantsaas.Dto.auth.UserResponseDto;
import org.example.multitenantsaas.Entity.Tenant;
import org.example.multitenantsaas.Entity.Users;
import org.example.multitenantsaas.Repository.Databas.repoTenants;
import org.example.multitenantsaas.Repository.Databas.repoUsers;
import org.example.multitenantsaas.Repository.Tenantrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class User_Mapper {


    @Autowired
    repoUsers repoUsers;
   public Users DtotoUser(RegisterRequestDto user_Dto){
       System.out.println(user_Dto.getUsername());
       System.out.println(user_Dto.getPassword());
       Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
       Users user =repoUsers.getUserByName(authentication.getName());
       System.out.println(user.getTenant().getId());
        Users users = new Users();
        users.setPassword(user_Dto.getPassword());
        users.setUsername(user_Dto.getUsername());

        users.setTenant(user.getTenant());
        return users;

    }
   public UserResponseDto UsertoDto(Users users){
        UserResponseDto user_Dto = new UserResponseDto();
        user_Dto.setId(users.getId());
        user_Dto.setTenantId(users.getTenant().getId());
        user_Dto.setUsername(users.getUsername());
        user_Dto.setRoles(users.getRole());
        return user_Dto;

    }
}
