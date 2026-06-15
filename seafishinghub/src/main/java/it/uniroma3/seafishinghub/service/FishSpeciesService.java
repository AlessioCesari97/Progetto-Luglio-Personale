package it.uniroma3.seafishinghub.service;



import it.uniroma3.seafishinghub.model.FishSpecies;

import it.uniroma3.seafishinghub.repository.FishSpeciesRepository;



import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;



import java.util.List;

import java.util.Optional;






@Service
public class FishSpeciesService {




    private final FishSpeciesRepository fishSpeciesRepository;





    public FishSpeciesService(
            FishSpeciesRepository fishSpeciesRepository){


        this.fishSpeciesRepository =
                fishSpeciesRepository;

    }








    @Transactional(readOnly=true)
    public List<FishSpecies> findAll(){


        return fishSpeciesRepository.findAll();


    }








    @Transactional(readOnly=true)
    public Optional<FishSpecies> findById(
            Long id){


        return fishSpeciesRepository.findById(id);


    }









    @Transactional
    public FishSpecies save(
            FishSpecies fishSpecies){



        return fishSpeciesRepository.save(
                fishSpecies
        );


    }










    @Transactional
    public void delete(
            Long id){





        FishSpecies fish =
                fishSpeciesRepository
                        .findById(id)
                        .orElseThrow();







        if(!fish.getCatches().isEmpty()){



            throw new RuntimeException(
                    "Non puoi eliminare una specie con catture registrate"
            );


        }






        fishSpeciesRepository.delete(
                fish
        );


    }




}