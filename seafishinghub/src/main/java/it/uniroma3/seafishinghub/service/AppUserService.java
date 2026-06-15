package it.uniroma3.seafishinghub.service;



import it.uniroma3.seafishinghub.model.AppUser;

import it.uniroma3.seafishinghub.repository.AppUserRepository;



import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;





@Service
public class AppUserService {





    private final AppUserRepository appUserRepository;






    public AppUserService(
            AppUserRepository appUserRepository){



        this.appUserRepository =
                appUserRepository;


    }









    @Transactional(readOnly = true)
    public AppUser findByUsername(
            String username){



        return appUserRepository
                .findByUsername(username)
                .orElseThrow();


    }









    @Transactional
    public AppUser save(
            AppUser user){



        return appUserRepository.save(
                user
        );


    }





}