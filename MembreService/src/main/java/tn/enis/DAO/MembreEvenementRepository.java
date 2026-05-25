package tn.enis.DAO;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import feign.Param;
import tn.enis.Entities.Membre_Evenement;
import tn.enis.Entities.Membre_Evenement_Id;

public interface MembreEvenementRepository extends JpaRepository<Membre_Evenement, Membre_Evenement_Id> {
	
    @Query("select me from Membre_Evenement me where me.id.membreId = :x")
    List<Membre_Evenement> findEvenementIdsByMembre(@Param("x") Long membreId);

    List<Membre_Evenement> findByIdEvenementId(Long evenementId);

    List<Membre_Evenement> findByIdMembreId(Long membreId);
    

    // Check if association exists
    boolean existsByIdEvenementIdAndIdMembreId(Long evenementId, Long membreId);

}
