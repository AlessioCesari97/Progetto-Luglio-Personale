package it.uniroma3.seafishinghub.controller;



import it.uniroma3.seafishinghub.model.Fisherman;

import it.uniroma3.seafishinghub.service.FishermanService;


import jakarta.validation.Valid;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.servlet.mvc.support.RedirectAttributes;




@Controller
@RequestMapping("/fishermen")
public class FishermanController {



    private final FishermanService fishermanService;





    public FishermanController(
            FishermanService fishermanService){


        this.fishermanService =
                fishermanService;

    }







    @GetMapping
    public String list(Model model){


        model.addAttribute(
                "fishermen",
                fishermanService.findAll()
        );


        return "fishermen";

    }








    @GetMapping("/{id}")
    public String detail(

            @PathVariable Long id,

            Model model){



        model.addAttribute(
                "fisherman",
                fishermanService.findById(id)
                        .orElseThrow()
        );


        return "fisherman-detail";


    }









    @GetMapping("/new")
    public String create(Model model){



        model.addAttribute(
                "fisherman",
                new Fisherman()
        );


        return "fisherman-form";


    }








    @PostMapping("/save")
    public String save(

            @Valid
            @ModelAttribute("fisherman")
            Fisherman fisherman,

            BindingResult result){



        if(result.hasErrors()){


            return "fisherman-form";

        }




        fishermanService.save(fisherman);



        return "redirect:/fishermen";


    }








    @GetMapping("/edit/{id}")
    public String edit(

            @PathVariable Long id,

            Model model){



        model.addAttribute(
                "fisherman",
                fishermanService.findById(id)
                        .orElseThrow()
        );


        return "fisherman-form";

    }








    @PostMapping("/delete/{id}")
    public String delete(

            @PathVariable Long id,

            RedirectAttributes redirectAttributes){





        try{


            fishermanService.delete(id);



        }catch(RuntimeException e){



            redirectAttributes.addFlashAttribute(

                    "errorMessage",

                    e.getMessage()

            );


        }






        return "redirect:/fishermen";


    }



}