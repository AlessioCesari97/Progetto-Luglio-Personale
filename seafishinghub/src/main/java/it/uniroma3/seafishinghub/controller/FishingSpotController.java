package it.uniroma3.seafishinghub.controller;



import it.uniroma3.seafishinghub.model.FishingSpot;

import it.uniroma3.seafishinghub.service.FishingSpotService;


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
@RequestMapping("/spots")
public class FishingSpotController {





    private final FishingSpotService fishingSpotService;





    public FishingSpotController(
            FishingSpotService fishingSpotService){


        this.fishingSpotService =
                fishingSpotService;


    }







    @GetMapping
    public String list(Model model){



        model.addAttribute(

                "spots",

                fishingSpotService.findAll()

        );



        return "spots";


    }








    @GetMapping("/{id}")
    public String detail(

            @PathVariable Long id,

            Model model){



        model.addAttribute(

                "spot",

                fishingSpotService
                        .findById(id)
                        .orElseThrow()

        );



        return "spot-detail";


    }








    @GetMapping("/new")
    public String create(Model model){



        model.addAttribute(

                "spot",

                new FishingSpot()

        );



        return "spot-form";


    }









    @PostMapping("/save")
    public String save(


            @Valid
            @ModelAttribute("spot")
            FishingSpot spot,


            BindingResult result,


            @RequestParam("file")
            MultipartFile file)


            throws IOException{






        if(result.hasErrors()){


            return "spot-form";


        }







        if(spot.getId()!=null){



            FishingSpot oldSpot =

                    fishingSpotService
                            .findById(spot.getId())
                            .orElseThrow();




            spot.setImage(

                    oldSpot.getImage()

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




            spot.setImage(fileName);


        }








        fishingSpotService.save(spot);




        return "redirect:/spots";


    }










    @GetMapping("/edit/{id}")
    public String edit(

            @PathVariable Long id,

            Model model){



        model.addAttribute(

                "spot",

                fishingSpotService
                        .findById(id)
                        .orElseThrow()

        );



        return "spot-form";


    }









    @PostMapping("/delete/{id}")
    public String delete(

            @PathVariable Long id,

            RedirectAttributes redirectAttributes){





        try{


            fishingSpotService.delete(id);


        }


        catch(RuntimeException e){



            redirectAttributes.addFlashAttribute(

                    "errorMessage",

                    e.getMessage()

            );


        }





        return "redirect:/spots";


    }



}