package tn.enis.DAO;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import feign.Param;
import tn.enis.Entities.Membre_Outil;
import tn.enis.Entities.Membre_Outil_Id;

public interface MembreOutilRepository extends JpaRepository<Membre_Outil, Membre_Outil_Id> {
	
    @Query("select mo from Membre_Outil mo where mo.id.membreId = :x")
    List<Membre_Outil> findOutilIdsByMembre(@Param("x") Long membreId);

    List<Membre_Outil> findByIdOutilId(Long outilId);

    List<Membre_Outil> findByIdMembreId(Long membreId);

    // Check if association exists
    boolean existsByIdOutilIdAndIdMembreId(Long outilId, Long membreId);

}
