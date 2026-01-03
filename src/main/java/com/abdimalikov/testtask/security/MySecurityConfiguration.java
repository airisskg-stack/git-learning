package com.abdimalikov.testtask.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

@Configuration
@EnableWebSecurity
public class MySecurityConfiguration {

//    @Bean
//    public UserDetailsManager userDetails(DataSource dataSource){
//        return new JdbcUserDetailsManager(dataSource);
//    }
//
//
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
//        httpSecurity.authorizeHttpRequests(configer->configer
//                .requestMatchers(HttpMethod.GET,"/user/get/**").hasRole("EMPLOYEE")
//                .requestMatchers(HttpMethod.GET,"/user/getAll").hasRole("EMPLOYEE")
//                .requestMatchers(HttpMethod.POST,"/user/save").hasRole("MANAGER")
//                .requestMatchers(HttpMethod.PUT,"/user/update/**").hasRole("MANAGER")
//                .requestMatchers(HttpMethod.DELETE,"/user/delete/**").hasRole("ADMIN")
//        );
//        httpSecurity.httpBasic(Customizer.withDefaults());
//        httpSecurity.csrf(csrf->csrf.disable());
//
//       return httpSecurity.build();
//
//    }
//        @Bean
//    public InMemoryUserDetailsManager inMemoryUserDetails(){
//        UserDetails userDetails = User.builder()
//                .username("Katya")
//                .password("{noop}Katya")
//                .roles("EMPLOYEE")
//                .build();
//        UserDetails userDetails1= User.builder()
//                .username("Turi")
//                .password("{noop}Turi")
//                .roles("EMPLOYEE","MANAGER")
//                .build();
//        UserDetails userDetails2= User.builder()
//                .username("Uzya")
//                .password("{noop}Uzya")
//                .roles("EMPLOYEE","MANAGER","ADMIN")
//                .build();
//        return new InMemoryUserDetailsManager(userDetails,userDetails1,userDetails2);
//    }

}
