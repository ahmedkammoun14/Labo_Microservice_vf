package tn.enis.dto;

import lombok.Data;
import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;

@Data
public class MembreRegistrationDTO {
    // Informations communes
    private String cin;
    private String nom;
    private String prenom;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private Date dateNaissance;
    private MultipartFile cvFile;
    private String cvPath; 
    private String type; // "etd" ou "ens"
    
    // Champs pour Etudiant
    private String diplome;
    private String sujet;
    private Long encadrantId;
    
    // Champs pour EnseignantChercheur
    private String grade;
    private String etablissement;
}