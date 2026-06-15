package it.uniroma3.seafishinghub.api;




import it.uniroma3.seafishinghub.dto.RankingDTO;


import it.uniroma3.seafishinghub.service.RankingService;



import org.springframework.web.bind.annotation.*;



import java.util.List;







@RestController

@RequestMapping("/api/ranking")

@CrossOrigin(origins = "http://localhost:5173")

public class RankingRestController {





    private final RankingService rankingService;






    public RankingRestController(
            RankingService rankingService){



        this.rankingService =
                rankingService;


    }








    @GetMapping("/{competitionId}")

    public List<RankingDTO> ranking(

            @PathVariable Long competitionId){



        return rankingService
                .getRanking(
                        competitionId
                );


    }



}