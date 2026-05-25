package tn.enis.DAO;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import tn.enis.Entities.EnseignantChercheur;
import tn.enis.Entities.Etudiant;

public interface EnseignantChercheurRepository extends JpaRepository<EnseignantChercheur, Long>{
	List<EnseignantChercheur>findByGrade(String grade);
	List<EnseignantChercheur>findByEtablissement(String etablissement);
	
}
