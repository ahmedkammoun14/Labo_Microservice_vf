package tn.enis.DAO;


import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import tn.enis.Entities.Membre;

public interface MembreRepository extends JpaRepository<Membre, Long> {
	Membre findByCin(String cin);
	List<Membre>findByNomStartingWith(String caractere);
	Membre findByEmail(String email);
	List<Membre> findByNom(String nom);
	 Optional<Membre> findByFirebaseUid(String firebaseUid);
	 boolean existsByFirebaseUid(String firebaseUid);    

}
