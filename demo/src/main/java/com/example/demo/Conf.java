package com.example.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
public class Conf {
    @Bean
    SecurityFilterChain SecurityFilterChain(HttpSecurity http) throws Exception {

        http.authorizeHttpRequests((authorizeHttpRequests)->{
            // authorizeHttpRequests.anyRequest().permitAll();
            authorizeHttpRequests.requestMatchers("/SignUp", "/Login").permitAll();
            authorizeHttpRequests.anyRequest().authenticated();
        }).httpBasic((httpBasic)->{
            // httpBasic.disable();
        }).sessionManagement((sessionManagement)->{
            sessionManagement.sessionCreationPolicy(SessionCreationPolicy.STATELESS);
        }).csrf((csrf)->{
            csrf.disable();
        });
        

        return http.build();
    }

    // @Bean
    // public MultipartResolver multipartResolver() {
    //     return new StandardServletMultipartResolver();
    // }


    @Bean
    public static BCryptPasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(){
        UserDetails nikhil = User.builder()
                .username("nikhil")
                .password(passwordEncoder().encode("123"))
                .roles("USER")
                .build();
        return new InMemoryUserDetailsManager(nikhil);
    }

}
