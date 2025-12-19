package org.example.multitenantsaas.Security;

import org.example.multitenantsaas.Entity.Users;
import org.example.multitenantsaas.Repository.Databas.repoUsers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
public class CustomerUserDetailsService implements UserDetailsService {
    @Autowired
    repoUsers repoUsers;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    Users user = repoUsers.getUserByName(username);
    if (user == null) {
        throw new UsernameNotFoundException(username);
    }
        return new CustomerUserDetials(user);
    }
}
