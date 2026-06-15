package it.uniroma3.seafishinghub.api;





import it.uniroma3.seafishinghub.dto.CompetitionDTO;


import it.uniroma3.seafishinghub.service.CompetitionService;



import org.springframework.web.bind.annotation.*;



import java.util.List;








@RestController

@RequestMapping("/api/competitions")

@CrossOrigin(origins = "http://localhost:5173")

public class CompetitionRestController {







    private final CompetitionService competitionService;








    public CompetitionRestController(

            CompetitionService competitionService){



        this.competitionService =
                competitionService;


    }








    @GetMapping

    public List<CompetitionDTO> competitions(){





        return competitionService
                .findAll()
                .stream()
                .map(c -> new CompetitionDTO(

                        c.getId(),

                        c.getName()

                ))
                .toList();


    }




}