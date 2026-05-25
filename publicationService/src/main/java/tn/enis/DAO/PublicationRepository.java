package tn.enis.DAO;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.webmvc.RepositoryRestController;

import tn.enis.Entity.Publication;
@RepositoryRestController
public interface PublicationRepository extends JpaRepository<Publication, Long>{

    List<Publication> findByTitreContaining(String mot);
   


    @Query("select p from Publication p where p.titre like :x")
    List<Publication> chercher(@Param("x") String motCle);
    
    List<Publication> findByType(String type);
    
    // Recherche par titre (contient)
    List<Publication> findByTitreContainingIgnoreCase(String titre);
    
    // Recherche par date
    List<Publication> findByDate(Date date);
    
    // Recherche par plage de dates
    List<Publication> findByDateBetween(Date startDate, Date endDate);



	Long countByType(String type);


	@Query("SELECT p FROM Publication p WHERE p.date > :date")
	List<Publication> findRecentPublications(@Param("date") Date startDate);
    
}
