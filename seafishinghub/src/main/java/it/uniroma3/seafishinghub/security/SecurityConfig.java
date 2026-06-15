package it.uniroma3.seafishinghub.security;



import org.springframework.context.annotation.Bean;

import org.springframework.context.annotation.Configuration;


import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;






@Configuration
public class SecurityConfig {





    @Bean
    public SecurityFilterChain filterChain(
            HttpSecurity http)
            throws Exception {




        http



                .authorizeHttpRequests(auth -> auth




                        // ADMIN


                        .requestMatchers(

                                "/admin/**",

                                "/species/new",
                                "/species/save",
                                "/species/edit/**",
                                "/species/delete/**",


                                "/spots/new",
                                "/spots/save",
                                "/spots/edit/**",
                                "/spots/delete/**",


                                "/fishermen/new",
                                "/fishermen/save",
                                "/fishermen/edit/**",
                                "/fishermen/delete/**",


                                "/catches/edit/**",
                                "/catches/delete/**"


                        )

                        .hasRole("ADMIN")








                        // USER + ADMIN CREA CATTURA


                        .requestMatchers(

                                "/catches/new",

                                "/catches/save"

                        )


                        .hasAnyRole(

                                "USER",

                                "ADMIN"

                        )








                        .anyRequest()

                        .permitAll()


                )







                .formLogin(login -> login


                        .loginPage("/login")


                        .defaultSuccessUrl("/", true)


                        .permitAll()

                )








                .logout(logout -> logout


                        .logoutSuccessUrl("/")


                        .permitAll()


                );








        return http.build();



    }









    @Bean
    public PasswordEncoder passwordEncoder(){


        return new BCryptPasswordEncoder();


    }




}