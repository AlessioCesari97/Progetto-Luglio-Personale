package it.uniroma3.seafishinghub.controller;



import it.uniroma3.seafishinghub.model.FishSpecies;

import it.uniroma3.seafishinghub.service.FishSpeciesService;


import jakarta.validation.Valid;


import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.validation.BindingResult;

import org.springframework.web.bind.annotation.*;

import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import org.springframework.web.multipart.MultipartFile;


import java.io.File;

import java.io.IOException;





@Controller
@RequestMapping("/species")
public class FishSpeciesController {




    private final FishSpeciesService fishSpeciesService;





    public FishSpeciesController(
            FishSpeciesService fishSpeciesService){


        this.fishSpeciesService =
                fishSpeciesService;


    }







    @GetMapping
    public String list(Model model){



        model.addAttribute(
                "species",
                fishSpeciesService.findAll()
        );



        return "species";


    }








    @GetMapping("/{id}")
    public String detail(

            @PathVariable Long id,

            Model model){



        model.addAttribute(

                "fish",

                fishSpeciesService
                        .findById(id)
                        .orElseThrow()

        );



        return "species-detail";


    }








    @GetMapping("/new")
    public String create(Model model){



        model.addAttribute(

                "fish",

                new FishSpecies()

        );



        return "species-form";


    }









    @PostMapping("/save")
    public String save(


            @Valid
            @ModelAttribute("fish")
            FishSpecies fish,


            BindingResult result,


            @RequestParam("file")
            MultipartFile file)


            throws IOException{





        if(result.hasErrors()){


            return "species-form";


        }






        if(fish.getId()!=null){



            FishSpecies oldFish =

                    fishSpeciesService
                            .findById(fish.getId())
                            .orElseThrow();




            fish.setImage(

                    oldFish.getImage()

            );


        }








        if(!file.isEmpty()){




            String fileName =
                    file.getOriginalFilename();




            String path =
                    "src/main/resources/static/images/";




            file.transferTo(

                    new File(

                            path + fileName

                    )

            );




            fish.setImage(fileName);


        }







        fishSpeciesService.save(fish);




        return "redirect:/species";


    }










    @GetMapping("/edit/{id}")
    public String edit(

            @PathVariable Long id,

            Model model){





        model.addAttribute(

                "fish",

                fishSpeciesService
                        .findById(id)
                        .orElseThrow()

        );




        return "species-form";


    }










    @PostMapping("/delete/{id}")
    public String delete(

            @PathVariable Long id,

            RedirectAttributes redirectAttributes){





        try{


            fishSpeciesService.delete(id);


        }


        catch(RuntimeException e){



            redirectAttributes.addFlashAttribute(

                    "errorMessage",

                    e.getMessage()

            );


        }





        return "redirect:/species";


    }



}