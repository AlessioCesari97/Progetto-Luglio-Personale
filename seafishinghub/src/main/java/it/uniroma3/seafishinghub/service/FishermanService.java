package it.uniroma3.seafishinghub.service;



import it.uniroma3.seafishinghub.model.Fisherman;

import it.uniroma3.seafishinghub.repository.FishermanRepository;



import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;



import java.util.List;

import java.util.Optional;





@Service
public class FishermanService {




    private final FishermanRepository fishermanRepository;





    public FishermanService(
            FishermanRepository fishermanRepository){


        this.fishermanRepository =
                fishermanRepository;


    }









    @Transactional(readOnly = true)
    public List<Fisherman> findAll(){



        return fishermanRepository.findAll();


    }









    @Transactional(readOnly = true)
    public Optional<Fisherman> findById(Long id){



        return fishermanRepository.findById(id);


    }










    @Transactional
    public Fisherman save(
            Fisherman fisherman){



        return fishermanRepository.save(
                fisherman
        );


    }









    @Transactional
    public void delete(
            Long id){



        Fisherman fisherman =
                fishermanRepository
                        .findById(id)
                        .orElseThrow();





        if(!fisherman.getCatches().isEmpty()){



            throw new RuntimeException(
                    "Non puoi eliminare un pescatore con catture"
            );


        }





        fishermanRepository.delete(
                fisherman
        );



    }




}