package it.uniroma3.seafishinghub.model;


import jakarta.validation.constraints.*;
import jakarta.persistence.*;

import java.time.LocalDateTime;





@Entity
public class Catch {




    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;





    @NotNull(message="Inserire il peso")
    @Positive(message="Il peso deve essere positivo")
    private Double weight;





    @NotNull(message="Inserire la lunghezza")
    @Positive(message="La lunghezza deve essere positiva")
    private Double length;





    private LocalDateTime catchDate;







    @NotNull(message="Selezionare un pescatore")
    @ManyToOne
    @JoinColumn(name="fisherman_id")
    private Fisherman fisherman;






    @NotNull(message="Selezionare una specie")
    @ManyToOne
    @JoinColumn(name="species_id")
    private FishSpecies species;







    @NotNull(message="Selezionare una competizione")
    @ManyToOne
    @JoinColumn(name="competition_id")
    private Competition competition;










    public Catch(){


        this.catchDate =
                LocalDateTime.now();


    }









    public Long getId(){

        return id;

    }





    public void setId(Long id){

        this.id = id;

    }










    public Double getWeight(){

        return weight;

    }






    public void setWeight(Double weight){

        this.weight = weight;

    }










    public Double getLength(){

        return length;

    }






    public void setLength(Double length){

        this.length = length;

    }











    public LocalDateTime getCatchDate(){

        return catchDate;

    }






    public void setCatchDate(
            LocalDateTime catchDate){

        this.catchDate = catchDate;

    }











    public Fisherman getFisherman(){

        return fisherman;

    }







    public void setFisherman(
            Fisherman fisherman){

        this.fisherman = fisherman;

    }










    public FishSpecies getSpecies(){

        return species;

    }







    public void setSpecies(
            FishSpecies species){

        this.species = species;

    }











    public Competition getCompetition(){

        return competition;

    }







    public void setCompetition(
            Competition competition){

        this.competition = competition;

    }




}