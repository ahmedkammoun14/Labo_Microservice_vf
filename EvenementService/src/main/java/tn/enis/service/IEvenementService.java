package tn.enis.service;

import java.util.Date;
import java.util.List;

import tn.enis.entities.Evenement;


public interface IEvenementService {
	Evenement saveEvenement(Evenement e);
    Evenement updateEvenement(Evenement e);
    void deleteEvenement(Long id);
    Evenement findEvenement(Long id);
    List<Evenement> findAllEvenements();
    List<Evenement> chercherParTitre(String mc);
    List<Evenement> chercherParLieu(String lieu);
	List<Evenement> chercherParDateDebut(Date date);
	List<Evenement> findAllEvenementsWithAuthors();
	Evenement getEvenementWithAuthors(Long id);
   

}
