package tn.enis.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.AllArgsConstructor;
import tn.enis.Bean.EvenementBean;
import tn.enis.Bean.OutilBean;
import tn.enis.Bean.PublicationBean;
import tn.enis.DAO.EnseignantChercheurRepository;
import tn.enis.DAO.EtudiantRepository;
import tn.enis.DAO.MembreEvenementRepository;
import tn.enis.DAO.MembreOutilRepository;
import tn.enis.DAO.MembrePubRepository;
import tn.enis.DAO.MembreRepository;
import tn.enis.Entities.EnseignantChercheur;
import tn.enis.Entities.Etudiant;
import tn.enis.Entities.Membre;
import tn.enis.Entities.Membre_Evenement;
import tn.enis.Entities.Membre_Evenement_Id;
import tn.enis.Entities.Membre_Outil;
import tn.enis.Entities.Membre_Outil_Id;
import tn.enis.Entities.Membre_Pub_Id;
import tn.enis.Entities.Membre_Publication;
import tn.enis.dto.EnseignantChercheurDTO;
import tn.enis.dto.EtudiantDTO;
import tn.enis.dto.MembreDTO;
import tn.enis.dto.MembreRegistrationDTO;
import tn.enis.mapper.MembreMapper;
import tn.enis.proxies.EvenementProxyService;
import tn.enis.proxies.OutilProxyService;
import tn.enis.proxies.PublicationProxyService;

@Service
@AllArgsConstructor
public class MembreImpl implements IMembreService {
    
    MembreRepository membreRepository;
    EtudiantRepository etudiantRepository;
    EnseignantChercheurRepository enseignantChercheurRepository;
    MembrePubRepository membrepubrepository;
    PublicationProxyService proxy;
    

    
    MembreOutilRepository membreOutilRepository;
    MembreEvenementRepository membreEvenementRepository;
    
    EvenementProxyService evenementProxyService;
    OutilProxyService outilProxyService;


    
    MembreMapper membreMapper;
    
    // ============== Méthodes CRUD avec DTO ==============
    
    @Override
    @Transactional
    public MembreDTO addMember(Membre m) {
        m.setCreatedAt(new Date());
        m.setUpdatedAt(new Date());
        Membre saved = membreRepository.save(m);
        return membreMapper.toDTO(saved);
    }
    
    @Override
    @Transactional
    public void deleteMember(Long id) {
        membreRepository.deleteById(id);
    }
    
    @Override
    @Transactional
    public MembreDTO updateMember(Long id, MembreRegistrationDTO dto) {
        // 1. Fetch the existing member
        Membre existingMembre = membreRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Membre non trouvé avec l'id: " + id));

        // 2. Update Common Fields (Except FirebaseUID and Email usually remain static)
        existingMembre.setCin(dto.getCin());
        existingMembre.setNom(dto.getNom());
        existingMembre.setPrenom(dto.getPrenom());
        existingMembre.setDateNaissance(dto.getDateNaissance());
        existingMembre.setCv(dto.getCvPath());
        existingMembre.setUpdatedAt(new Date());

        // 3. Handle Type-Specific Fields using "instanceof"
        if (existingMembre instanceof Etudiant && "etd".equals(dto.getType())) {
            Etudiant etudiant = (Etudiant) existingMembre;
            etudiant.setDiplome(dto.getDiplome());
            etudiant.setSujet(dto.getSujet());

            if (dto.getEncadrantId() != null) {
                EnseignantChercheur encadrant = enseignantChercheurRepository
                    .findById(dto.getEncadrantId())
                    .orElseThrow(() -> new RuntimeException("Encadrant non trouvé"));
                etudiant.setEncadrant(encadrant);
            }
        } 
        else if (existingMembre instanceof EnseignantChercheur && "ens".equals(dto.getType())) {
            EnseignantChercheur enseignant = (EnseignantChercheur) existingMembre;
            enseignant.setGrade(dto.getGrade());
            enseignant.setEtablissement(dto.getEtablissement());
        }

        // 4. Save and Return
        Membre updatedMembre = membreRepository.save(existingMembre);
        return membreMapper.toDTO(updatedMembre);
    }
    
    @Override
    public MembreDTO findMember(Long id) {
        Membre m = membreRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Membre non trouvé avec l'id: " + id));
        return membreMapper.toDTO(m);
    }
    @Override
    public Membre getUserByEmail(String email) {
        return membreRepository.findByEmail(email);
    }
    
    @Override
    public List<MembreDTO> findAll() {
        return membreRepository.findAll().stream()
            .map(membreMapper::toDTO)
            .collect(Collectors.toList());
    }
    
    // ============== Méthodes Firebase ==============
    
    @Override
    public MembreDTO findByFirebaseUid(String firebaseUid) {
        Membre membre = membreRepository.findByFirebaseUid(firebaseUid)
            .orElseThrow(() -> new RuntimeException("Membre non trouvé avec firebaseUid: " + firebaseUid));
        return membreMapper.toDTO(membre);
    }
    
    @Override
    @Transactional
    public MembreDTO createMembre(String firebaseUid, String email, MembreRegistrationDTO dto) {
        // Vérifier si le membre existe déjà
        if (membreRepository.existsByFirebaseUid(firebaseUid)) {
            throw new RuntimeException("Un membre avec ce Firebase UID existe déjà");
        }
        
        if (membreRepository.findByEmail(email) != null) {
            throw new RuntimeException("Un membre avec cet email existe déjà");
        }
        
        Membre membre;
        
        if ("etd".equals(dto.getType())) {
            Etudiant etudiant = new Etudiant();
            etudiant.setDateInscription(new Date());
            etudiant.setDiplome(dto.getDiplome());
            etudiant.setSujet(dto.getSujet());
            
            // Associer l'encadrant si fourni
            if (dto.getEncadrantId() != null) {
                EnseignantChercheur encadrant = enseignantChercheurRepository
                    .findById(dto.getEncadrantId())
                    .orElseThrow(() -> new RuntimeException("Encadrant non trouvé"));
                etudiant.setEncadrant(encadrant);
            }
            
            membre = etudiant;
            
        } else if ("ens".equals(dto.getType())) {
            EnseignantChercheur enseignant = new EnseignantChercheur();
            enseignant.setDateInscription(new Date());
            enseignant.setGrade(dto.getGrade());
            enseignant.setEtablissement(dto.getEtablissement());
            
            membre = enseignant;
            
        } else {
            throw new IllegalArgumentException("Type de membre invalide: " + dto.getType());
        }
        
        // Champs communs
        membre.setFirebaseUid(firebaseUid);
        membre.setEmail(email);
        membre.setCin(dto.getCin());
        membre.setNom(dto.getNom());
        membre.setPrenom(dto.getPrenom());
        membre.setDateNaissance(dto.getDateNaissance());
        membre.setCv(dto.getCvPath());
        membre.setCreatedAt(new Date());
        membre.setUpdatedAt(new Date());
        
        membre = membreRepository.save(membre);
        return membreMapper.toDTO(membre);
    }
    
    @Override
    public boolean existsByFirebaseUid(String firebaseUid) {
        return membreRepository.existsByFirebaseUid(firebaseUid);
    }
    
    // ============== Filtrage par propriété ==============
    
    @Override
    public Membre findByCin(String cin) {
        return membreRepository.findByCin(cin);
    }
    
    @Override
    public Membre findByEmail(String email) {
        return membreRepository.findByEmail(email);
    }
    
    @Override
    public List<Membre> findByNom(String nom) {
        return membreRepository.findByNom(nom);
    }
    
    
    // ============== Recherche spécifique des étudiants ==============
    
    @Override
    public List<EtudiantDTO> findByDiplome(String diplome) {
        return etudiantRepository.findByDiplome(diplome).stream()
            .map(membreMapper::toEtudiantDTO)
            .collect(Collectors.toList());
    }
    
    // ============== Recherche spécifique des enseignants ==============
    
    @Override
    public List<EnseignantChercheurDTO> findByGrade(String grade) {
        return enseignantChercheurRepository.findByGrade(grade).stream()
            .map(membreMapper::toEnseignantDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<EnseignantChercheurDTO> findByEtablissement(String etablissement) {
        return enseignantChercheurRepository.findByEtablissement(etablissement).stream()
            .map(membreMapper::toEnseignantDTO)
            .collect(Collectors.toList());
    }
    
    // ============== Relations ==============
    
    @Override
    @Transactional
    public void affectEtudiantToEnseignant(long idE, long idEn) {
        Etudiant e = etudiantRepository.findById(idE)
            .orElseThrow(() -> new RuntimeException("Etudiant non trouvé"));
        EnseignantChercheur ens = enseignantChercheurRepository.findById(idEn)
            .orElseThrow(() -> new RuntimeException("Enseignant non trouvé"));
        
        e.setEncadrant(ens);
        e.setUpdatedAt(new Date());
        etudiantRepository.save(e);
    }
    
    @Override
    public List<EtudiantDTO> chercherByEncadrant(EnseignantChercheur ens) {
        return etudiantRepository.findByEncadrant(ens).stream()
            .map(membreMapper::toEtudiantDTO)
            .collect(Collectors.toList());
    }
    
    // ============== Publications ==============
    
    @Override
    @Transactional
    public void affecterauteurTopublication(Long idauteur, Long idpub) {
        Membre mbr = membreRepository.findById(idauteur)
            .orElseThrow(() -> new RuntimeException("Membre non trouvé"));
        
        Membre_Publication mbs = new Membre_Publication();
        mbs.setAuteur(mbr);
        mbs.setId(new Membre_Pub_Id(idauteur, idpub));
        membrepubrepository.save(mbs);
    }
    
    @Override
    @Transactional
    public void removeAuteurFromPublication(Long idauteur, Long idpub) {
        Membre_Pub_Id id = new Membre_Pub_Id(idpub, idauteur);
        membrepubrepository.deleteById(id);
    }
    
    @Override
    public List<PublicationBean> findPublicationparauteur(Long idauteur) {
        List<PublicationBean> pubs = new ArrayList<PublicationBean>();
        List<Membre_Publication> idpubs = membrepubrepository.findpubId(idauteur);
        
        idpubs.forEach(s -> {
            try {
                PublicationBean pub = proxy.findPublicationById(s.getId().getPublicationId());
                if (pub != null) {
                    pubs.add(pub);
                }
            } catch (Exception e) {
                System.err.println("Erreur lors de la récupération de la publication: " + e.getMessage());
            }
        });
        
        return pubs;
    }
    
    // ============== Zidthom tw ==============


	@Override
	public void effecterEtudiantEnseignant(Long id_ens, Long id_etd) {
		// TODO Auto-generated method stub
		Etudiant etd = etudiantRepository.findById(id_etd).get();
		EnseignantChercheur ens = enseignantChercheurRepository.findById(id_ens).get();
		etd.setEncadrant(ens);
		etudiantRepository.save(etd); // RQQQQQQQQQQQQQQ tafarra9 bin save wel upadate bil id
	}
	
	

	@Override
	public List<Etudiant> findEtudiantsByEnseignant(EnseignantChercheur ens) {
		return etudiantRepository.findByEncadrant(ens);
	}

	@Override
	public List<MembreDTO> findAuteursByPublicationId(Long publicationId) {
		// TODO Auto-generated method stub
        List<Membre_Publication> associations = 
        		membrepubrepository.findByIdPublicationId(publicationId);
            
            return associations.stream()
                .map(Membre_Publication::getAuteur)
                .map(membreMapper::toDTO)
                .collect(Collectors.toList());
            
	}
	
	

	@Override
	public List<Long> findPublicationIdsByMembreId(Long membreId) {
        List<Membre_Publication> associations = 
        		membrepubrepository.findByIdAuteurId(membreId);
            
            return associations.stream()
                .map(mp -> mp.getId().getPublicationId())
                .collect(Collectors.toList());	
	}
	


	@Override
	@Transactional
	public void affecterMembreToEvenement(Long idmembre, Long idevent) {
	    Membre mbr = membreRepository.findById(idmembre)
	        .orElseThrow(() -> new RuntimeException("Membre non trouvé"));
	    
	    Membre_Evenement me = new Membre_Evenement();
	    me.setMembre(mbr);
	    me.setId(new Membre_Evenement_Id(idmembre, idevent));
	    membreEvenementRepository.save(me);
	}




	@Override
	public long countEtudiantsByEnseignant(Long enseignantId) {
	    EnseignantChercheur ens = enseignantChercheurRepository.findById(enseignantId)
	        .orElseThrow(() -> new RuntimeException("Enseignant non trouvé"));

	    return etudiantRepository.countByEncadrant(ens);
	}
	
	
	
	
	
	
	
	
	
	@Override
	@Transactional
	public void removeMembreFromEvenement(Long idmembre, Long idevent) {
	    Membre_Evenement_Id id = new Membre_Evenement_Id(idmembre, idevent);
	    membreEvenementRepository.deleteById(id);
	}

	@Override
	public List<EvenementBean> findEvenementsByMembreId(Long idmembre) {
	    List<EvenementBean> events = new ArrayList<>();
	    List<Membre_Evenement> ids = membreEvenementRepository.findByIdMembreId(idmembre);
	    
	    ids.forEach(me -> {
	        try {
	            EvenementBean event = evenementProxyService.findEvenementById(me.getId().getEvenementId());
	            if (event != null) {
	                events.add(event);
	            }
	        } catch (Exception e) {
	            System.err.println("Erreur lors de la récupération de l'événement: " + e.getMessage());
	        }
	    });
	    
	    return events;
	}

	@Override
	public List<Long> findEvenementIdsByMembreId(Long idmembre) {
	    List<Membre_Evenement> associations = membreEvenementRepository.findByIdMembreId(idmembre);
	    return associations.stream()
	        .map(me -> me.getId().getEvenementId())
	        .collect(Collectors.toList());
	}

	@Override
	public List<MembreDTO> findMembresByEvenementId(Long idevent) {
	    List<Membre_Evenement> associations = membreEvenementRepository.findByIdEvenementId(idevent);
	    return associations.stream()
	        .map(Membre_Evenement::getMembre)
	        .map(membreMapper::toDTO)
	        .collect(Collectors.toList());
	}

	@Override
	public List<Long> findEvenementsIdsByMembreId(Long idmembre) {
	    List<Membre_Evenement> associations = membreEvenementRepository.findByIdMembreId(idmembre);
	    return associations.stream()
	        .map(mo -> mo.getId().getEvenementId())
	        .collect(Collectors.toList());
	}

	
	

	
	@Override
	@Transactional
	public void affecterMembreToOutil(Long idmembre, Long idoutil) {
	    Membre mbr = membreRepository.findById(idmembre)
	        .orElseThrow(() -> new RuntimeException("Membre non trouvé"));
	    
	    Membre_Outil mo = new Membre_Outil();
	    mo.setMembre(mbr);
	    mo.setId(new Membre_Outil_Id(idmembre, idoutil));
	    membreOutilRepository.save(mo);
	}

	@Override
	@Transactional
	public void removeMembreFromOutil(Long idmembre, Long idoutil) {
	    Membre_Outil_Id id = new Membre_Outil_Id(idmembre, idoutil);
	    membreOutilRepository.deleteById(id);
	}

	@Override
	public List<OutilBean> findOutilsParMembre(Long idmembre) {
	    List<OutilBean> outils = new ArrayList<>();
	    List<Membre_Outil> ids = membreOutilRepository.findByIdMembreId(idmembre);
	    
	    ids.forEach(mo -> {
	        try {
	            OutilBean outil = outilProxyService.findOutilById(mo.getId().getOutilId());
	            if (outil != null) {
	                outils.add(outil);
	            }
	        } catch (Exception e) {
	            System.err.println("Erreur lors de la récupération de l'outil: " + e.getMessage());
	        }
	    });
	    
	    return outils;
	}

	@Override
	public List<Long> findOutilIdsByMembreId(Long idmembre) {
	    List<Membre_Outil> associations = membreOutilRepository.findByIdMembreId(idmembre);
	    return associations.stream()
	        .map(mo -> mo.getId().getOutilId())
	        .collect(Collectors.toList());
	}

	@Override
	public List<MembreDTO> findMembresByOutilId(Long idoutil) {
	    List<Membre_Outil> associations = membreOutilRepository.findByIdOutilId(idoutil);
	    return associations.stream()
	        .map(Membre_Outil::getMembre)
	        .map(membreMapper::toDTO)
	        .collect(Collectors.toList());
	}

	@Override
	public void removeAllAuteurFromPublication(Long idPub) {
	    List<Membre_Publication> auteurs = membrepubrepository.findByIdPublicationId(idPub);

	    membrepubrepository.deleteAll(auteurs);
	}



}