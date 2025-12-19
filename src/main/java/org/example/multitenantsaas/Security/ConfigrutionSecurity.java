package org.example.multitenantsaas.Security;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import org.example.multitenantsaas.ExceptionHandler.CustomAccessDeniedHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class ConfigrutionSecurity  {
    @Autowired
    Jwtfliter jwtfliter;
    @Autowired
    CustomAccessDeniedHandler  accessDeniedHandler;
    @Autowired
    CustomerUserDetailsService customerUserDetailsService;
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.csrf(csrf -> csrf.disable())
                .httpBasic(Customizer.withDefaults())
                .exceptionHandling(custome -> custome.accessDeniedHandler(accessDeniedHandler))
                .authorizeHttpRequests(authorizeRequests ->{
                    authorizeRequests.requestMatchers("/login").permitAll();
                    authorizeRequests.requestMatchers("/adduser","/addproject","/addtask","/getalluserintenant","/getallprojecstintenant","/getalltask","/getalltaskbystatus","/setstatus").hasAnyRole("SUPER_ADMIN","ADMIN");
                    authorizeRequests.requestMatchers("/register","/addtenant","/getalluser","/gatalltenant").hasRole("SUPER_ADMIN");
                    authorizeRequests.anyRequest().authenticated();
                    })
                .addFilterBefore(jwtfliter, UsernamePasswordAuthenticationFilter.class)
                ;
        return http.build();
                }
    @Bean
    public AuthenticationManager  authenticationManagerBean(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }
    @Bean
    public BCryptPasswordEncoder bCryptPasswordEncoder() {
        return new BCryptPasswordEncoder(10);
    }
    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider(customerUserDetailsService);
        daoAuthenticationProvider.setPasswordEncoder(bCryptPasswordEncoder());
        return daoAuthenticationProvider;
    }
}
