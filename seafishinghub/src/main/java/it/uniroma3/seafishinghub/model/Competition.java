package it.uniroma3.seafishinghub.model;



import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;






@Entity
public class Competition {




    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;




    @NotBlank(message = "Il nome della competizione è obbligatorio")
    @Size(max = 100, message = "Nome troppo lungo")
    private String name;




    @NotNull(message = "La data è obbligatoria")
    private LocalDate date;




    @Size(max = 500, message = "Descrizione troppo lunga")
    private String description;





    @NotNull(message = "Selezionare uno spot")
    @ManyToOne
    @JoinColumn(name = "spot_id")
    private FishingSpot spot;







    @ManyToMany
    @JoinTable(

            name = "competition_fisherman",


            joinColumns =
            @JoinColumn(name = "competition_id"),


            inverseJoinColumns =
            @JoinColumn(name = "fisherman_id")

    )
    private List<Fisherman> fishermen =
            new ArrayList<>();










    @OneToMany(mappedBy = "competition")
    private List<Catch> catches =
            new ArrayList<>();









    public Competition(){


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










    public LocalDate getDate(){

        return date;

    }





    public void setDate(LocalDate date){

        this.date = date;

    }










    public String getDescription(){

        return description;

    }





    public void setDescription(String description){

        this.description = description;

    }










    public FishingSpot getSpot(){

        return spot;

    }





    public void setSpot(FishingSpot spot){

        this.spot = spot;

    }









    public List<Fisherman> getFishermen(){

        return fishermen;

    }






    public void setFishermen(
            List<Fisherman> fishermen){

        this.fishermen = fishermen;

    }









    public List<Catch> getCatches(){

        return catches;

    }





    public void setCatches(List<Catch> catches){

        this.catches = catches;

    }




}
