package it.uniroma3.seafishinghub.service;



import it.uniroma3.seafishinghub.model.Competition;

import it.uniroma3.seafishinghub.repository.CompetitionRepository;



import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;



import java.time.LocalDate;

import java.util.List;

import java.util.Optional;






@Service
public class CompetitionService {




    private final CompetitionRepository competitionRepository;






    public CompetitionService(
            CompetitionRepository competitionRepository){


        this.competitionRepository =
                competitionRepository;


    }








    @Transactional(readOnly=true)
    public List<Competition> findAll(){


        return competitionRepository.findAll();

    }









    @Transactional(readOnly=true)
    public Optional<Competition> findById(
            Long id){


        return competitionRepository.findById(id);


    }









    @Transactional
    public Competition save(
            Competition competition){


        return competitionRepository.save(
                competition
        );


    }










    @Transactional
    public void delete(
            Long id){




        Competition competition =
                competitionRepository
                        .findById(id)
                        .orElseThrow();





        if(!competition.getCatches().isEmpty()){



            throw new RuntimeException(
                    "Non puoi eliminare una competizione con catture"
            );


        }





        competition.getFishermen().clear();





        competitionRepository.delete(
                competition
        );


    }









    @Transactional(readOnly=true)
    public List<Competition> futureCompetitions(){



        return competitionRepository
                .findByDateAfter(
                        LocalDate.now()
                );



    }





}