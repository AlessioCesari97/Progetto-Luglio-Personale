package it.uniroma3.seafishinghub.service;



import it.uniroma3.seafishinghub.dto.RankingDTO;

import it.uniroma3.seafishinghub.repository.CatchRepository;


import org.springframework.stereotype.Service;


import java.util.List;






@Service
public class RankingService {




    private final CatchRepository catchRepository;






    public RankingService(
            CatchRepository catchRepository){


        this.catchRepository =
                catchRepository;

    }








    public List<RankingDTO> getRanking(

            Long competitionId){



        return catchRepository
                .rankingCompetition(
                        competitionId
                );


    }




}