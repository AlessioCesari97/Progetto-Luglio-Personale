package it.uniroma3.seafishinghub.controller;



import it.uniroma3.seafishinghub.service.CompetitionService;


import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.*;







@Controller
@RequestMapping("/competitions")
public class CompetitionController {





    private final CompetitionService competitionService;







    public CompetitionController(
            CompetitionService competitionService){


        this.competitionService =
                competitionService;

    }










    // LISTA PUBBLICA


    @GetMapping
    public String list(Model model){



        model.addAttribute(

                "competitions",

                competitionService.findAll()

        );



        return "competitions";


    }










    // DETTAGLIO PUBBLICO


    @GetMapping("/{id}")
    public String detail(


            @PathVariable Long id,


            Model model){






        model.addAttribute(

                "competition",

                competitionService
                        .findById(id)
                        .orElseThrow()

        );






        return "competition-detail";


    }




}