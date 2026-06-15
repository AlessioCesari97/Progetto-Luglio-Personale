package it.uniroma3.seafishinghub.repository;



import it.uniroma3.seafishinghub.model.Fisherman;


import org.springframework.data.jpa.repository.JpaRepository;


import java.util.Optional;





public interface FishermanRepository
        extends JpaRepository<Fisherman, Long> {





    Optional<Fisherman> findByNickname(
            String nickname
    );





}