package tn.enis.mapper;

import org.springframework.stereotype.Component;
import tn.enis.Entities.*;
import tn.enis.dto.*;

import java.util.Collections;
import java.util.stream.Collectors;

@Component
public class MembreMapper {
    
    public MembreDTO toDTO(Membre membre) {
    	MembreDTO dto = new MembreDTO() {}; // anonymous since abstract
        if (membre == null) return null;
        else if (membre instanceof Etudiant) {
        	dto =  toEtudiantDTO((Etudiant) membre);
        } else if (membre instanceof EnseignantChercheur) {
        	dto = toEnseignantDTO((EnseignantChercheur) membre);
        }

        dto.setPubs(membre.getPubs() != null ? membre.getPubs() : Collections.emptyList());
        dto.setEvts(membre.getEvts() != null ? membre.getEvts() : Collections.emptyList());
        dto.setOutils(membre.getOutils() != null ? membre.getOutils() : Collections.emptyList());

        return dto;
    }
    
    public EtudiantDTO toEtudiantDTO(Etudiant etudiant) {
        EtudiantDTO dto = new EtudiantDTO();
        dto.setId(etudiant.getId());
        dto.setFirebaseUid(etudiant.getFirebaseUid());
        dto.setCin(etudiant.getCin());
        dto.setNom(etudiant.getNom());
        dto.setPrenom(etudiant.getPrenom());
        dto.setDateNaissance(etudiant.getDateNaissance());
        dto.setCv(etudiant.getCv());
        dto.setEmail(etudiant.getEmail());
        dto.setType("etd");
        dto.setDateInscription(etudiant.getDateInscription());
        dto.setDiplome(etudiant.getDiplome());
        dto.setSujet(etudiant.getSujet());
        
        if (etudiant.getEncadrant() != null) {
            dto.setEncadrantId(etudiant.getEncadrant().getId());
            dto.setEncadrant(toEnseignantDTO(etudiant.getEncadrant()));
        }
        
        return dto;
    }
    
    public EnseignantChercheurDTO toEnseignantDTO(EnseignantChercheur enseignant) {
        EnseignantChercheurDTO dto = new EnseignantChercheurDTO();
        dto.setId(enseignant.getId());
        dto.setFirebaseUid(enseignant.getFirebaseUid());
        dto.setCin(enseignant.getCin());
        dto.setNom(enseignant.getNom());
        dto.setPrenom(enseignant.getPrenom());
        dto.setDateNaissance(enseignant.getDateNaissance());
        dto.setCv(enseignant.getCv());
        dto.setEmail(enseignant.getEmail());
        dto.setType("ens");
        dto.setDateInscription(enseignant.getDateInscription());
        dto.setGrade(enseignant.getGrade());
        dto.setEtablissement(enseignant.getEtablissement());
        
        if (enseignant.getEtudiants() != null) {
            dto.setEtudiantIds(
                enseignant.getEtudiants().stream()
                    .map(Etudiant::getId)
                    .collect(Collectors.toList())
            );
        }
        
        return dto;
    }
    
    public Etudiant toEtudiantEntity(EtudiantDTO dto) {
        Etudiant etudiant = new Etudiant();
        etudiant.setId(dto.getId());
        etudiant.setFirebaseUid(dto.getFirebaseUid());
        etudiant.setCin(dto.getCin());
        etudiant.setNom(dto.getNom());
        etudiant.setPrenom(dto.getPrenom());
        etudiant.setDateNaissance(dto.getDateNaissance());
        etudiant.setCv(dto.getCv());
        etudiant.setEmail(dto.getEmail());
        etudiant.setDateInscription(dto.getDateInscription());
        etudiant.setDiplome(dto.getDiplome());
        etudiant.setSujet(dto.getSujet());
        
        return etudiant;
    }
    
    public EnseignantChercheur toEnseignantEntity(EnseignantChercheurDTO dto) {
        EnseignantChercheur enseignant = new EnseignantChercheur();
        enseignant.setId(dto.getId());
        enseignant.setFirebaseUid(dto.getFirebaseUid());
        enseignant.setCin(dto.getCin());
        enseignant.setNom(dto.getNom());
        enseignant.setPrenom(dto.getPrenom());
        enseignant.setDateNaissance(dto.getDateNaissance());
        enseignant.setCv(dto.getCv());
        enseignant.setEmail(dto.getEmail());
        enseignant.setDateInscription(dto.getDateInscription());
        enseignant.setGrade(dto.getGrade());
        enseignant.setEtablissement(dto.getEtablissement());
        
        return enseignant;
    }
    
    public MembreRegistrationDTO toRegistrationDTO(EnseignantChercheur ens) {
        if (ens == null) return null;
        
        MembreRegistrationDTO dto = new MembreRegistrationDTO();
        dto.setCin(ens.getCin());
        dto.setNom(ens.getNom());
        dto.setPrenom(ens.getPrenom());
        dto.setDateNaissance(ens.getDateNaissance());
        dto.setCvPath(ens.getCv());
        dto.setType("ens"); // Hardcoded since we know it's an Enseignant
        
        // Enseignant specific fields
        dto.setGrade(ens.getGrade());
        dto.setEtablissement(ens.getEtablissement());
        
        return dto;
    }
    
    
    public PublicMembreDTO toPubDto(Membre membre) {
        if (membre == null) return null;

        PublicMembreDTO dto = new PublicMembreDTO() {}; // anonymous since abstract
        dto.setId(membre.getId());
        dto.setNom(membre.getNom());
        dto.setPrenom(membre.getPrenom());
        dto.setDateNaissance(membre.getDateNaissance());
        dto.setCv(membre.getCv());
        dto.setEmail(membre.getEmail());

        // Determine type
        if (membre instanceof Etudiant) {
            dto.setType("etd");
        } else if (membre instanceof EnseignantChercheur) {
            dto.setType("ens");
        } else {
            dto.setType("unknown");
        }

        dto.setPubs(membre.getPubs() != null ? membre.getPubs() : Collections.emptyList());
        dto.setEvts(membre.getEvts() != null ? membre.getEvts() : Collections.emptyList());
        dto.setOutils(membre.getOutils() != null ? membre.getOutils() : Collections.emptyList());

        return dto;
    }
}