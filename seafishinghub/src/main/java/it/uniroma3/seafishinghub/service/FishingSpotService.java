package it.uniroma3.seafishinghub.service;



import it.uniroma3.seafishinghub.model.FishingSpot;

import it.uniroma3.seafishinghub.repository.FishingSpotRepository;



import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;



import java.util.List;
import java.util.Optional;






@Service
public class FishingSpotService {





    private final FishingSpotRepository fishingSpotRepository;






    public FishingSpotService(
            FishingSpotRepository fishingSpotRepository){


        this.fishingSpotRepository =
                fishingSpotRepository;

    }








    @Transactional(readOnly=true)
    public List<FishingSpot> findAll(){


        return fishingSpotRepository.findAll();


    }








    @Transactional(readOnly=true)
    public Optional<FishingSpot> findById(
            Long id){


        return fishingSpotRepository.findById(id);


    }








    @Transactional
    public FishingSpot save(
            FishingSpot spot){


        return fishingSpotRepository.save(spot);


    }








    @Transactional
    public void delete(
            Long id){



        FishingSpot spot =
                fishingSpotRepository
                        .findById(id)
                        .orElseThrow();





        if(!spot.getCompetitions().isEmpty()){



            throw new RuntimeException(
                    "Non puoi eliminare uno spot con competizioni"
            );


        }





        fishingSpotRepository.delete(
                spot
        );


    }




}