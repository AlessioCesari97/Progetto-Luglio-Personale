package it.uniroma3.seafishinghub.model;



import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import jakarta.validation.constraints.*;




@Entity
public class FishSpecies {




    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;







    @NotBlank(message = "Il nome della specie è obbligatorio")
    @Size(max = 50,
            message = "Nome troppo lungo")
    private String name;








    @NotBlank(message = "Il nome scientifico è obbligatorio")
    @Size(max = 100,
            message = "Nome scientifico troppo lungo")
    private String scientificName;








    @NotNull(message = "Inserire la misura minima")
    @Positive(message = "La misura deve essere positiva")
    private Double minimumSize;








    @Size(max = 500,
            message = "Descrizione troppo lunga")
    private String description;







    @OneToMany(mappedBy = "species")
    private List<Catch> catches =
            new ArrayList<>();





    private String image;



    public FishSpecies(){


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









    public String getScientificName(){

        return scientificName;

    }




    public void setScientificName(String scientificName){

        this.scientificName = scientificName;

    }









    public Double getMinimumSize(){

        return minimumSize;

    }




    public void setMinimumSize(Double minimumSize){

        this.minimumSize = minimumSize;

    }










    public String getDescription(){

        return description;

    }





    public void setDescription(String description){

        this.description = description;

    }










    public List<Catch> getCatches(){

        return catches;

    }





    public void setCatches(List<Catch> catches){

        this.catches = catches;

    }

    public String getImage(){

        return image;

    }


    public void setImage(String image){

        this.image = image;

    }



}
