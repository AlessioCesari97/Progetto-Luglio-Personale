package it.uniroma3.seafishinghub.repository;



import it.uniroma3.seafishinghub.model.FishSpecies;


import org.springframework.data.jpa.repository.JpaRepository;


import java.util.Optional;





public interface FishSpeciesRepository
        extends JpaRepository<FishSpecies, Long> {




    Optional<FishSpecies> findByName(
            String name
    );




}