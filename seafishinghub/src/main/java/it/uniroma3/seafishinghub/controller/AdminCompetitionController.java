package it.uniroma3.seafishinghub.controller;



import it.uniroma3.seafishinghub.model.Competition;


import it.uniroma3.seafishinghub.service.CompetitionService;

import it.uniroma3.seafishinghub.service.FishingSpotService;

import it.uniroma3.seafishinghub.service.FishermanService;



import jakarta.validation.Valid;


import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.validation.BindingResult;

import org.springframework.web.bind.annotation.*;

import org.springframework.web.servlet.mvc.support.RedirectAttributes;




@Controller
@RequestMapping("/admin/competitions")
public class AdminCompetitionController {





    private final CompetitionService competitionService;


    private final FishingSpotService fishingSpotService;


    private final FishermanService fishermanService;









    public AdminCompetitionController(


            CompetitionService competitionService,


            FishingSpotService fishingSpotService,


            FishermanService fishermanService){





        this.competitionService =
                competitionService;



        this.fishingSpotService =
                fishingSpotService;



        this.fishermanService =
                fishermanService;


    }












    @GetMapping("/new")
    public String create(
            Model model){






        model.addAttribute(

                "competition",

                new Competition()

        );




        loadFormData(model);





        return "competition-form";


    }












    @PostMapping("/save")
    public String save(



            @Valid

            @ModelAttribute("competition")
            Competition competition,



            BindingResult result,



            Model model){







        if(result.hasErrors()){



            loadFormData(model);



            return "competition-form";

        }








        competitionService.save(
                competition
        );






        return "redirect:/competitions";



    }












    @GetMapping("/edit/{id}")
    public String edit(


            @PathVariable Long id,


            Model model){






        model.addAttribute(

                "competition",

                competitionService
                        .findById(id)
                        .orElseThrow()

        );





        loadFormData(model);





        return "competition-form";


    }












    @PostMapping("/delete/{id}")
    public String delete(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes){



        try{


            competitionService.delete(id);



        }catch(RuntimeException e){



            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    e.getMessage()
            );


        }




        return "redirect:/competitions";

    }












    private void loadFormData(
            Model model){






        model.addAttribute(

                "spots",

                fishingSpotService.findAll()

        );






        model.addAttribute(

                "fishermen",

                fishermanService.findAll()

        );


    }



}