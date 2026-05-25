package tn.enis.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.ws.rs.core.HttpHeaders;
import lombok.AllArgsConstructor;
import tn.enis.Bean.EvenementBean;
import tn.enis.Bean.OutilBean;
import tn.enis.Bean.PublicationBean;
import tn.enis.Entities.EnseignantChercheur;
import tn.enis.Entities.Etudiant;
import tn.enis.Entities.Membre;
import tn.enis.Service.FileStorageService;
import tn.enis.Service.IMembreService;
import tn.enis.dto.*;
import tn.enis.mapper.MembreMapper;

@RestController
@RequestMapping("/members")

@AllArgsConstructor
public class MemberRestController {
    
    IMembreService memberService;
    
	MembreMapper membreMapper;
	
    FileStorageService fileStorageService;

    
    
    // ============== Endpoints Firebase ==============
    
    /**
     * Obtenir le profil de l'utilisateur connecté via Firebase UID
     */
    @GetMapping("/me")
    public ResponseEntity<MembreDTO> getCurrentUser(
        @RequestHeader(value = "X-User-UID", required = false) String firebaseUid
    ) {
        if (firebaseUid == null || firebaseUid.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        
        try {
            MembreDTO membre = memberService.findByFirebaseUid(firebaseUid);
            return ResponseEntity.ok(membre);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    @GetMapping("/search/{email:.+}")
    public Membre getUserByEmail(@PathVariable String email) {
        Membre membre = memberService.getUserByEmail(email);
        if (membre != null) {
            return membre;
        } else {
            throw new RuntimeException("Utilisateur non trouvé avec l'email: " + email);
        }
    }
    
    /**
     * Créer un profil membre après inscription Firebase
     */
    @PostMapping(
    	    value = "/register",
    	    consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<?> registerMember(
        @RequestHeader(value = "X-User-UID", required = false) String firebaseUid,
        @RequestHeader(value = "X-User-Email", required = false) String email,
        @ModelAttribute  MembreRegistrationDTO membreDTO
    ) {
        if (firebaseUid == null || email == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body("Firebase UID et Email requis");
        }
        
        try {
            // Vérifier si le membre existe déjà
            if (memberService.existsByFirebaseUid(firebaseUid)) {
                return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Un profil existe déjà pour cet utilisateur");
            }
            
            if (membreDTO.getCvFile() != null && !(membreDTO.getCvFile().isEmpty()) ) {
                String cvPath = fileStorageService.storeCvFile(membreDTO.getCvFile(), membreDTO.getCin());
                membreDTO.setCvPath(cvPath);
            }
            
            MembreDTO membre = memberService.createMembre(firebaseUid, email, membreDTO);

            return ResponseEntity.status(HttpStatus.CREATED).body(membre);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body("Erreur lors de la création du profil: " + e.getMessage());
        }
    }
    
    // ============== Endpoints CRUD classiques ==============
    
    /**
     * Liste de tous les membres
     */
    @GetMapping
    public ResponseEntity<List<MembreDTO>> findMembres() {
        List<MembreDTO> membres = memberService.findAll();
        return ResponseEntity.ok(membres);
    }
    
    /**
     * Obtenir un membre par ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<MembreDTO> findOneMemberById(@PathVariable("id") Long id) {
        try {
            MembreDTO membre = memberService.findMember(id);
            return ResponseEntity.ok(membre);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    
    /**
     * Rechercher un membre par CIN
     */
    @GetMapping("/search/cin")
    public ResponseEntity<Membre> findOneMemberByCin(@RequestParam("cin") String cin) {
        Membre membre = memberService.findByCin(cin);
        if (membre != null) {
            return ResponseEntity.ok(membre);
        }
        return ResponseEntity.notFound().build();
    }
    
    /**
     * Rechercher un membre par Email
     */
    @GetMapping("/search/email")
    public ResponseEntity<Membre> findOneMemberByEmail(@RequestParam("email") String email) {
        Membre membre = memberService.findByEmail(email);
        if (membre != null) {
            return ResponseEntity.ok(membre);
        }
        return ResponseEntity.notFound().build();
    }
    
    // ============== Création de membres (pour admin ou tests) ==============
    
    /**
     * Créer un enseignant
     */
    @PostMapping("/enseignant")
    public ResponseEntity<MembreDTO> addEnseignant(@RequestBody EnseignantChercheur m) {
        try {
            MembreDTO membre = memberService.addMember(m);
            return ResponseEntity.status(HttpStatus.CREATED).body(membre);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    
    /**
     * Créer un étudiant
     */
    @PostMapping("/etudiant")
    public ResponseEntity<MembreDTO> addEtudiant(@RequestBody Etudiant e) {
        try {
            MembreDTO membre = memberService.addMember(e);
            return ResponseEntity.status(HttpStatus.CREATED).body(membre);
        } catch (Exception e1) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    
    // ============== Mise à jour ==============
    
    /**
     * Mettre à jour un étudiant
     */
    @PutMapping("/etudiant/{id}")
    public ResponseEntity<MembreDTO> updateEtudiant(
        @PathVariable("id") Long id,
        @RequestHeader(value = "X-User-UID", required = false) String firebaseUid,
        @RequestBody Etudiant p
    ) {
        try {
            // Vérifier que l'utilisateur met à jour son propre profil

            return null;
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    
    /**
     * Mettre à jour un enseignant
     */
    @PutMapping(value =  "/enseignant/{id}",
    consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    
    public ResponseEntity<MembreDTO> updateEnseignant(
        @PathVariable("id") Long id,
        @ModelAttribute MembreRegistrationDTO registrationDto
    ) {
        try {
            System.out.println("Processing update for ID: " + id);
            
            // 1. Security Check
            /*
            if (firebaseUid != null) {
                MembreDTO existingMembre = memberService.findMember(id);
                if (!existingMembre.getFirebaseUid().equals(firebaseUid)) {
                    return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
                }
            }
            */
            
            // 2. Map Entity to RegistrationDTO
            // Assuming you injected MembreMapper as 'membreMapper'
            //MembreRegistrationDTO registrationDto = membreMapper.toRegistrationDTO(p);
            
            EnseignantChercheurDTO enseignant = (EnseignantChercheurDTO) memberService.findMember(id);

            
            // Handle CV file upload
            if (registrationDto.getCvFile() != null && !registrationDto.getCvFile().isEmpty()) {
                // Delete old CV if exists
                if (enseignant.getCv() != null) {
                    fileStorageService.deleteFile(enseignant.getCv());
                }
                String cvPath = fileStorageService.storeCvFile(registrationDto.getCvFile(), registrationDto.getCin());
                enseignant.setCv(cvPath);
            }
            
            // 3. Call the update service
            // Note: Ensure your service method signature is updateMember(Long id, MembreRegistrationDTO dto)
            MembreDTO updated = memberService.updateMember(id, registrationDto);
            
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            System.err.println("Error during update: " + e.getMessage());
            e.printStackTrace(); // This helps you see the REAL error in the console
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    
    
    /**
     * Download CV file
     */
    @GetMapping("/{id}/cv/download")
    public ResponseEntity<Resource> downloadCV(@PathVariable Long id) {
        try {
            MembreDTO member = memberService.findMember(id);
            
            if (member == null || member.getCv() == null) {
                return ResponseEntity.notFound().build();
            }
            
            Resource resource = fileStorageService.loadFileAsResource(member.getCv());
            
            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_PDF)
                    .header(HttpHeaders.CONTENT_DISPOSITION, 
                            "attachment; filename=\"" + member.getNom() + "_" + member.getPrenom() + "_CV.pdf\"")
                    .body(resource);
                    
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // ============== Suppression ==============
    
    /**
     * Supprimer un membre
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMembre(
        @PathVariable("id") Long id,
        @RequestHeader(value = "X-User-UID", required = false) String firebaseUid
    ) {
        try {
            // Vérifier que l'utilisateur supprime son propre profil
            if (firebaseUid != null) {
                MembreDTO membre = memberService.findMember(id);
                if (!membre.getFirebaseUid().equals(firebaseUid)) {
                    return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
                }
            }
            
            memberService.deleteMember(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    
    // ============== Recherches spécifiques ==============
    
    /**
     * Rechercher étudiants par diplôme
     */
    @GetMapping("/etudiants/diplome/{diplome}")
    public ResponseEntity<List<EtudiantDTO>> findByDiplome(@PathVariable String diplome) {
        List<EtudiantDTO> etudiants = memberService.findByDiplome(diplome);
        return ResponseEntity.ok(etudiants);
    }
    
    /**
     * Rechercher enseignants par grade
     */
    @GetMapping("/enseignants/grade/{grade}")
    public ResponseEntity<List<EnseignantChercheurDTO>> findByGrade(@PathVariable String grade) {
        List<EnseignantChercheurDTO> enseignants = memberService.findByGrade(grade);
        return ResponseEntity.ok(enseignants);
    }
    
    /**
     * Rechercher enseignants par établissement
     */
    @GetMapping("/enseignants/etablissement/{etablissement}")
    public ResponseEntity<List<EnseignantChercheurDTO>> findByEtablissement(
        @PathVariable String etablissement
    ) {
        List<EnseignantChercheurDTO> enseignants = memberService.findByEtablissement(etablissement);
        return ResponseEntity.ok(enseignants);
    }
    
    // ============== Relations ==============
    
    /**
     * Affecter un étudiant à un encadrant
     */
    @PutMapping("/etudiant/{idE}/encadrant/{idEn}")
    public ResponseEntity<Void> affectEtudiantToEnseignant(
        @PathVariable Long idE,
        @PathVariable Long idEn
    ) {
        try {
            memberService.affectEtudiantToEnseignant(idE, idEn);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    
    // ============== Publications ==============
    
    /**
     * Obtenir un membre avec toutes ses publications
     */
    @GetMapping("/fullmember/{id}")
    public ResponseEntity<Membre> findAFullMember(@PathVariable(name = "id") Long id) {
        try {
            // Récupérer le membre (l'entité complète pour compatibilité)
            MembreDTO membreDTO = memberService.findMember(id);
            Membre mbr = memberService.findByEmail(membreDTO.getEmail());
            
            // Ajouter les publications
            List<PublicationBean> pubs = memberService.findPublicationparauteur(id);
            mbr.setPubs(pubs);
            
            List<EvenementBean> evts = memberService.findEvenementsByMembreId(id);
            mbr.setEvts(evts);
            
            List<OutilBean> outils = memberService.findOutilsParMembre(id);
            mbr.setOutils(outils);
            
            return ResponseEntity.ok(mbr);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    
    
    @GetMapping("/fullmember")
    public ResponseEntity<List<MembreDTO>> findAllFullMembers() {
        try {
            // 1️⃣ Get all members
            List<MembreDTO> allMembersDTO = memberService.findAll();

            // 2️⃣ Map each member to Membre entity and load collections
            List<MembreDTO> members = allMembersDTO.stream().map(dto -> {
                Membre mbr = memberService.findByEmail(dto.getEmail());

                // Add publications
                List<PublicationBean> pubs = memberService.findPublicationparauteur(dto.getId());
                mbr.setPubs(pubs);

                // Add events
                List<EvenementBean> evts = memberService.findEvenementsByMembreId(dto.getId());
                mbr.setEvts(evts);

                // Add tools
                List<OutilBean> outils = memberService.findOutilsParMembre(dto.getId());
                mbr.setOutils(outils);

                // Map to public DTO
                return membreMapper.toDTO(mbr);
            }).toList();

            return ResponseEntity.ok(members);

        } catch (Exception e) {
            // Optional: log error
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    @GetMapping("/fullmemberpub")
    public ResponseEntity<List<PublicMembreDTO>> findAllFullPubMembers() {
        try {
            // 1️⃣ Get all members
            List<MembreDTO> allMembersDTO = memberService.findAll();

            // 2️⃣ Map each member to Membre entity and load collections
            List<PublicMembreDTO> publicMembers = allMembersDTO.stream().map(dto -> {
                Membre mbr = memberService.findByEmail(dto.getEmail());

                // Add publications
                List<PublicationBean> pubs = memberService.findPublicationparauteur(dto.getId());
                mbr.setPubs(pubs);

                // Add events
                List<EvenementBean> evts = memberService.findEvenementsByMembreId(dto.getId());
                mbr.setEvts(evts);

                // Add tools
                List<OutilBean> outils = memberService.findOutilsParMembre(dto.getId());
                mbr.setOutils(outils);

                // Map to public DTO
                return membreMapper.toPubDto(mbr);
            }).toList();

            return ResponseEntity.ok(publicMembers);

        } catch (Exception e) {
            // Optional: log error
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    @GetMapping("/fullmemberpub/{id}")
    public ResponseEntity<PublicMembreDTO> findAFullPubMember(@PathVariable(name = "id") Long id) {
        try {
            // Récupérer le membre (l'entité complète pour compatibilité)
            MembreDTO membreDTO = memberService.findMember(id);
            Membre mbr = memberService.findByEmail(membreDTO.getEmail());
            
            
            
            // Ajouter les publications
            List<PublicationBean> pubs = memberService.findPublicationparauteur(id);
            mbr.setPubs(pubs);
            
            List<EvenementBean> evts = memberService.findEvenementsByMembreId(id);
            mbr.setEvts(evts);
            
            List<OutilBean> outils = memberService.findOutilsParMembre(id);
            mbr.setOutils(outils);
            
            PublicMembreDTO membrePub = membreMapper.toPubDto(mbr);
            
            return ResponseEntity.ok(membrePub);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    
    /**
     * Affecter une publication à un auteur
     */
    @PostMapping("/{idAuteur}/publications/{idPub}")
    public ResponseEntity<Void> affecterPublicationToAuteur(
        @PathVariable Long idAuteur,
        @PathVariable Long idPub
    ) {
        try {
            memberService.affecterauteurTopublication(idAuteur, idPub);
            return ResponseEntity.status(HttpStatus.CREATED).build();
        } catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    
    /**
     * Obtenir toutes les publications d'un auteur
     */
    @GetMapping("/{idAuteur}/publications")
    public ResponseEntity<List<PublicationBean>> findPublicationsByAuteur(
        @PathVariable Long idAuteur
    ) {
        try {
            List<PublicationBean> pubs = memberService.findPublicationparauteur(idAuteur);
            return ResponseEntity.ok(pubs);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    
    
    
    
    @GetMapping("/by-publication/{publicationId}")
    public ResponseEntity<List<MembreDTO>> getAuteursByPublication(
            @PathVariable Long publicationId) {
        
        List<MembreDTO> auteurs = memberService
            .findAuteursByPublicationId(publicationId);
            
        return ResponseEntity.ok(auteurs);
    }
    
    @GetMapping("/enseignants/{id}/etudiants/count")
    public ResponseEntity<Long> countEtudiantsByEnseignant(
            @PathVariable Long id) {

        try {
            long count = memberService.countEtudiantsByEnseignant(id);
            return ResponseEntity.ok(count);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
    
 // Dans MemberRestController.java

    @PostMapping("evenement/affecter")
    public ResponseEntity<Void> affecterMembreAEvent(
        @RequestParam Long idMembre, 
        @RequestParam Long idEvent) {
        try {
            memberService.affecterMembreToEvenement(idMembre, idEvent);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    @PostMapping("/outil/affecter")
    public ResponseEntity<Void> affecterMembreAOutil(
        @RequestParam Long idMembre, 
        @RequestParam Long idOutil) {
        try {
            memberService.affecterMembreToOutil(idMembre, idOutil);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    
    
    
    /**
     * Affecter un membre à un événement
     */
    @PostMapping("/{membreId}/evenements/{evenementId}")
    public ResponseEntity<Void> affecterMembreToEvenement(
            @PathVariable Long membreId,
            @PathVariable Long evenementId) {
        try {
            memberService.affecterMembreToEvenement(membreId, evenementId);
            return ResponseEntity.status(HttpStatus.CREATED).build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Obtenir tous les événements d’un membre
     */
    @GetMapping("/{membreId}/evenements")
    public ResponseEntity<List<EvenementBean>> getEvenementsByMembre(
            @PathVariable Long membreId) {
        try {
            return ResponseEntity.ok(
                memberService.findEvenementsByMembreId(membreId)
            );
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Obtenir tous les membres d’un événement
     */
    @GetMapping("/by-evenement/{evenementId}")
    public ResponseEntity<List<MembreDTO>> getMembresByEvenement(
            @PathVariable Long evenementId) {
        return ResponseEntity.ok(
            memberService.findMembresByEvenementId(evenementId)
        );
    }

    
    /**
     * Affecter un outil à un membre
     */
    @PostMapping("/{membreId}/outils/{outilId}")
    public ResponseEntity<Void> affecterOutilToMembre(
            @PathVariable Long membreId,
            @PathVariable Long outilId) {
        try {
            memberService.affecterMembreToOutil(membreId, outilId);
            return ResponseEntity.status(HttpStatus.CREATED).build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Obtenir les outils d’un membre
     */
    @GetMapping("/{membreId}/outils")
    public ResponseEntity<List<OutilBean>> getOutilsByMembre(
            @PathVariable Long membreId) {
        return ResponseEntity.ok(
            memberService.findOutilsParMembre(membreId)
        );
    }


    
    @GetMapping("/by-outil/{outilId}")
    public List<MembreDTO> getMembresByOutil(
            @PathVariable Long outilId) {
        return memberService.findMembresByOutilId(outilId);
    }
    
    @DeleteMapping("/publications/{idPub}")
    public ResponseEntity<Void> retirerPublicationFromAllAuteur(
        @PathVariable Long idPub
    ) {
        try {
            memberService.removeAllAuteurFromPublication(idPub);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    /**
     * Retirer un membre d'un événement
     */
    @DeleteMapping("/{membreId}/evenements/{evenementId}")
    public ResponseEntity<Void> retirerMembreFromEvenement(
        @PathVariable Long membreId,
        @PathVariable Long evenementId
    ) {
        try {
            memberService.removeMembreFromEvenement(membreId, evenementId);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    /**
     * Retirer un outil d'un membre
     */
    @DeleteMapping("/{membreId}/outils/{outilId}")
    public ResponseEntity<Void> retirerOutilFromMembre(
        @PathVariable Long membreId,
        @PathVariable Long outilId
    ) {
        try {
            memberService.removeMembreFromOutil(membreId, outilId);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    
    


}