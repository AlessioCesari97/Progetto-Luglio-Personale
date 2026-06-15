package it.uniroma3.seafishinghub.security;



import it.uniroma3.seafishinghub.model.AppUser;

import it.uniroma3.seafishinghub.repository.AppUserRepository;



import org.springframework.security.core.userdetails.*;

import org.springframework.stereotype.Service;






@Service
public class CustomUserDetailsService
        implements UserDetailsService {




    private final AppUserRepository appUserRepository;





    public CustomUserDetailsService(
            AppUserRepository appUserRepository){



        this.appUserRepository =
                appUserRepository;


    }








    @Override
    public UserDetails loadUserByUsername(
            String username)
            throws UsernameNotFoundException {




        AppUser user =
                appUserRepository
                        .findByUsername(username)

                        .orElseThrow(
                                () ->
                                        new UsernameNotFoundException(
                                                "Utente non trovato"
                                        )
                        );





        return User

                .withUsername(
                        user.getUsername()
                )


                .password(
                        user.getPassword()
                )


                .roles(
                        user.getRole()
                )


                .build();



    }





}