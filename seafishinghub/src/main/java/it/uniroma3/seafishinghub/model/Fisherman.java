package it.uniroma3.seafishinghub.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.ArrayList;
import java.util.List;



@Entity
public class Fisherman {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;



    @NotBlank(message = "Il nome è obbligatorio")
    @Size(max = 50, message = "Il nome è troppo lungo")
    private String firstName;



    @NotBlank(message = "Il cognome è obbligatorio")
    @Size(max = 50, message = "Il cognome è troppo lungo")
    private String lastName;



    @NotBlank(message = "Il nickname è obbligatorio")
    @Size(max = 30, message = "Nickname troppo lungo")
    private String nickname;



    @NotNull(message = "Inserire gli anni di esperienza")
    @Min(value = 0, message = "Gli anni non possono essere negativi")
    @Max(value = 80, message = "Valore non valido")
    private Integer experienceYears;





    @OneToMany(mappedBy = "fisherman")
    private List<Catch> catches =
            new ArrayList<>();






    public Long getId() {

        return id;

    }



    public void setId(Long id) {

        this.id = id;

    }





    public String getFirstName() {

        return firstName;

    }



    public void setFirstName(String firstName) {

        this.firstName = firstName;

    }





    public String getLastName() {

        return lastName;

    }



    public void setLastName(String lastName) {

        this.lastName = lastName;

    }





    public String getNickname() {

        return nickname;

    }



    public void setNickname(String nickname) {

        this.nickname = nickname;

    }





    public Integer getExperienceYears() {

        return experienceYears;

    }



    public void setExperienceYears(Integer experienceYears) {

        this.experienceYears = experienceYears;

    }





    public List<Catch> getCatches() {

        return catches;

    }



    public void setCatches(List<Catch> catches) {

        this.catches = catches;

    }


}