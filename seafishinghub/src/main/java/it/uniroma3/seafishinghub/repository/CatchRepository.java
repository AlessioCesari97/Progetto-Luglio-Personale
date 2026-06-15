package it.uniroma3.seafishinghub.repository;



import it.uniroma3.seafishinghub.dto.RankingDTO;

import it.uniroma3.seafishinghub.model.Catch;


import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Query;

import org.springframework.data.repository.query.Param;


import java.util.List;






public interface CatchRepository
        extends JpaRepository<Catch, Long> {







    List<Catch> findBySpeciesName(
            String name
    );







    List<Catch> findByFishermanId(
            Long id
    );








    @Query("""
            select c
            from Catch c
            join fetch c.species
            where c.fisherman.id = :id
            """)

    List<Catch> findFishermanCatchesWithSpecies(

            @Param("id") Long id

    );









    @Query("""
            select new it.uniroma3.seafishinghub.dto.RankingDTO(
            
                c.fisherman.nickname,
                
                sum(c.weight),
                
                count(c)
            )
            
            from Catch c
            
            where c.competition.id = :competitionId
            
            group by c.fisherman.nickname
            
            order by sum(c.weight) desc
            
            """)

    List<RankingDTO> rankingCompetition(

            @Param("competitionId")
            Long competitionId

    );



}