package it.uniroma3.seafishinghub.repository;



import it.uniroma3.seafishinghub.model.Competition;


import org.springframework.data.jpa.repository.JpaRepository;


import java.time.LocalDate;
import java.util.List;






public interface CompetitionRepository
        extends JpaRepository<Competition, Long> {





    List<Competition> findByDateAfter(
            LocalDate date
    );




}