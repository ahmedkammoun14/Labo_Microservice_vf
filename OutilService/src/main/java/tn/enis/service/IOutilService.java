package tn.enis.service;

import java.util.List;

import tn.enis.entity.Outil;



public interface IOutilService {

	 Outil saveOutil(Outil o);
	    Outil updateOutil(Outil o);
	    void deleteOutil(Long id);
	    Outil findOutil(Long id);
	    List<Outil> findAllOutils();
	    List<Outil> chercherParSource(String mc);
	    

		Outil getOutilWithAuthors(Long id);
		List<Outil> findAllOutilsWithAuthors();
	   
	    
	    
}