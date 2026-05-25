package tn.enis.DAO;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import tn.enis.Entities.Membre_Pub_Id;
import tn.enis.Entities.Membre_Publication;

public interface MembrePubRepository extends JpaRepository<Membre_Publication, Membre_Pub_Id> {
	@Query("select m from Membre_Publication m where m.id.auteurId =:x")
	List<Membre_Publication> findpubId(@Param("x") Long autId);

	List<Membre_Publication> findByIdPublicationId(Long publicationId);

	List<Membre_Publication> findByIdAuteurId(Long membreId);

    
    // Check if association exists
    boolean existsByIdPublicationIdAndIdAuteurId(Long publicationId, Long auteurId);
}