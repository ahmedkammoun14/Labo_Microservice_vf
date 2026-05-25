package tn.enis.DAO;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import tn.enis.Entities.EnseignantChercheur;
import tn.enis.Entities.Etudiant;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
	List<Etudiant>findByDiplome(String diplome);
	List<Etudiant>findByDiplomeOrderByDateInscriptionDesc(String diplome);
	List<Etudiant>findByEncadrant(EnseignantChercheur ens);
	
	 long countByEncadrant(EnseignantChercheur ens);
}
