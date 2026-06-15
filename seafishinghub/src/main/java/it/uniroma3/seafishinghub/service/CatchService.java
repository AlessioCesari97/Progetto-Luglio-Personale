package it.uniroma3.seafishinghub.service;
import it.uniroma3.seafishinghub.model.Catch;
import it.uniroma3.seafishinghub.repository.CatchRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;


@Service
public class CatchService {



    private final CatchRepository catchRepository;



    public CatchService(
            CatchRepository catchRepository){


        this.catchRepository =
                catchRepository;

    }





    @Transactional(readOnly=true)
    public List<Catch> findAll(){


        return catchRepository.findAll();


    }






    @Transactional
    public Catch save(Catch catchFish){


        return catchRepository.save(catchFish);


    }






    @Transactional(readOnly=true)
    public List<Catch> findBySpecies(
            String name){


        return catchRepository.findBySpeciesName(name);


    }





    @Transactional(readOnly=true)
    public List<Catch> findFishermanCatches(
            Long fishermanId){


        return catchRepository
                .findFishermanCatchesWithSpecies(
                        fishermanId
                );


    }




    @Transactional(readOnly = true)
    public Optional<Catch> findById(
            Long id){



        return catchRepository.findById(id);


    }




    @Transactional
    public void delete(
            Long id){



        catchRepository.deleteById(id);


    }




}