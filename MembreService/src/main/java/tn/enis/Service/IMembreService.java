package tn.enis.Service;

import java.util.List;

import tn.enis.Bean.EvenementBean;
import tn.enis.Bean.OutilBean;
import tn.enis.Bean.PublicationBean;
import tn.enis.Entities.EnseignantChercheur;
import tn.enis.Entities.Etudiant;
import tn.enis.Entities.Membre;
import tn.enis.dto.*;

public interface IMembreService {
    // Crud sur les membres avec DTO
    public MembreDTO addMember(Membre m);
    public void deleteMember(Long id);
   
    public MembreDTO findMember(Long id);
    public List<MembreDTO> findAll();
    
    // Méthodes spécifiques Firebase
    public MembreDTO findByFirebaseUid(String firebaseUid);
    public MembreDTO createMembre(String firebaseUid, String email, MembreRegistrationDTO dto);
    public boolean existsByFirebaseUid(String firebaseUid);
    
    // Filtrage par propriété
    public Membre findByCin(String cin);
    public Membre findByEmail(String email);
    public List<Membre> findByNom(String nom);
    
    // Recherche spécifique des étudiants
    public List<EtudiantDTO> findByDiplome(String diplome);
    
    // Recherche spécifique des enseignants
    public List<EnseignantChercheurDTO> findByGrade(String grade);
    public List<EnseignantChercheurDTO> findByEtablissement(String etablissement);
    
    // Relations
    public void affectEtudiantToEnseignant(long idE, long idEn);
    public List<EtudiantDTO> chercherByEncadrant(EnseignantChercheur ens);
    
    // Publications
    public void affecterauteurTopublication(Long idauteur, Long idpub);
    public List<PublicationBean> findPublicationparauteur(Long idauteur);


    
	public void effecterEtudiantEnseignant (Long id_ens, Long id_etd);
	
	public List<Etudiant> findEtudiantsByEnseignant (EnseignantChercheur ens);
	
	public List<MembreDTO> findAuteursByPublicationId(Long publicationId);
	public List<Long> findPublicationIdsByMembreId(Long membreId);
	void removeAuteurFromPublication(Long idauteur, Long idpub);
	
	

	
	List<Long> findEvenementIdsByMembreId(Long idmembre);
	

  long countEtudiantsByEnseignant(Long enseignantId);
  MembreDTO updateMember(Long id, MembreRegistrationDTO dto);
  
	  void affecterMembreToEvenement(Long membreId, Long evenementId);
	  List<EvenementBean> findEvenementsByMembreId(Long membreId);
	  List<MembreDTO> findMembresByEvenementId(Long evenementId);
	  void removeMembreFromEvenement(Long idmembre, Long idevent);
	List<Long> findEvenementsIdsByMembreId(Long idmembre);

	  
	void affecterMembreToOutil(Long idmembre, Long idoutil);
	void removeMembreFromOutil(Long idmembre, Long idoutil);
	List<OutilBean> findOutilsParMembre(Long idmembre);
	List<Long> findOutilIdsByMembreId(Long idmembre);
	List<MembreDTO> findMembresByOutilId(Long idoutil);
	public void removeAllAuteurFromPublication(Long idPub);
	public Membre getUserByEmail(String email);


}