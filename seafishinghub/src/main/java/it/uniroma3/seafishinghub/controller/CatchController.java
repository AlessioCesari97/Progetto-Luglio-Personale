package it.uniroma3.seafishinghub.controller;



import it.uniroma3.seafishinghub.model.Catch;

import it.uniroma3.seafishinghub.service.CatchService;
import it.uniroma3.seafishinghub.service.CompetitionService;
import it.uniroma3.seafishinghub.service.FishermanService;
import it.uniroma3.seafishinghub.service.FishSpeciesService;


import jakarta.validation.Valid;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;





@Controller
@RequestMapping("/catches")
public class CatchController {



    private final CatchService catchService;

    private final FishermanService fishermanService;

    private final FishSpeciesService fishSpeciesService;

    private final CompetitionService competitionService;





    public CatchController(
            CatchService catchService,
            FishermanService fishermanService,
            FishSpeciesService fishSpeciesService,
            CompetitionService competitionService){


        this.catchService = catchService;

        this.fishermanService = fishermanService;

        this.fishSpeciesService = fishSpeciesService;

        this.competitionService = competitionService;

    }






    @GetMapping
    public String list(Model model){


        model.addAttribute(
                "catches",
                catchService.findAll()
        );


        return "catches";

    }







    @GetMapping("/new")
    public String create(Model model){


        model.addAttribute(
                "catchFish",
                new Catch()
        );


        loadData(model);


        return "catch-form";

    }








    @PostMapping("/save")
    public String save(

            @Valid
            @ModelAttribute("catchFish")
            Catch catchFish,

            BindingResult result,

            Model model){



        if(result.hasErrors()){


            loadData(model);


            return "catch-form";

        }



        catchService.save(catchFish);


        return "redirect:/catches";


    }









    @GetMapping("/edit/{id}")
    public String edit(

            @PathVariable Long id,

            Model model){



        model.addAttribute(
                "catchFish",
                catchService.findById(id)
                        .orElseThrow()
        );


        loadData(model);


        return "catch-form";

    }








    @PostMapping("/delete/{id}")
    public String delete(

            @PathVariable Long id){



        catchService.delete(id);


        return "redirect:/catches";

    }








    private void loadData(Model model){



        model.addAttribute(
                "fishermen",
                fishermanService.findAll()
        );


        model.addAttribute(
                "species",
                fishSpeciesService.findAll()
        );


        model.addAttribute(
                "competitions",
                competitionService.findAll()
        );


    }




    @GetMapping("/{id}")
    public String detail(

            @PathVariable Long id,

            Model model){



        model.addAttribute(

                "catchFish",

                catchService
                        .findById(id)
                        .orElseThrow()

        );



        return "catch-detail";


    }


}