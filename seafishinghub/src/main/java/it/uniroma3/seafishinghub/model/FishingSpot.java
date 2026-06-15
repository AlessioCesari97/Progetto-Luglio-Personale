package it.uniroma3.seafishinghub.model;




import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import jakarta.validation.constraints.*;




@Entity
public class FishingSpot {




    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;






    @NotBlank(message = "Il nome dello spot è obbligatorio")
    @Size(max = 80,
            message = "Nome troppo lungo")
    private String name;






    @NotBlank(message = "La posizione è obbligatoria")
    @Size(max = 100,
            message = "Posizione troppo lunga")
    private String location;







    @NotBlank(message = "Inserire il tipo di mare")
    @Size(max = 50,
            message = "Tipo mare troppo lungo")
    private String seaType;








    @Size(max = 500,
            message = "Descrizione troppo lunga")
    private String description;



    private String image;




    @OneToMany(mappedBy = "spot")
    private List<Competition> competitions =
            new ArrayList<>();










    public FishingSpot(){


    }










    public Long getId(){

        return id;

    }




    public void setId(Long id){

        this.id = id;

    }








    public String getName(){

        return name;

    }





    public void setName(String name){

        this.name = name;

    }









    public String getLocation(){

        return location;

    }





    public void setLocation(String location){

        this.location = location;

    }









    public String getSeaType(){

        return seaType;

    }





    public void setSeaType(String seaType){

        this.seaType = seaType;

    }









    public String getDescription(){

        return description;

    }





    public void setDescription(String description){

        this.description = description;

    }











    public List<Competition> getCompetitions(){

        return competitions;

    }





    public void setCompetitions(List<Competition> competitions){

        this.competitions = competitions;

    }

    public String getImage(){

        return image;

    }


    public void setImage(String image){

        this.image = image;

    }


}