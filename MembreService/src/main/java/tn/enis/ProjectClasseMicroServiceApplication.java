package tn.enis;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import tn.enis.Bean.PublicationBean;
import tn.enis.DAO.EnseignantChercheurRepository;
import tn.enis.DAO.EtudiantRepository;
import tn.enis.DAO.MembrePubRepository;
import tn.enis.DAO.MembreRepository;
import tn.enis.Entities.EnseignantChercheur;
import tn.enis.Entities.Etudiant;
import tn.enis.Entities.Membre;
import tn.enis.Service.IMembreService;
import tn.enis.Service.MembreImpl;
import tn.enis.proxies.PublicationProxyService;

@SpringBootApplication
@AllArgsConstructor
@EnableDiscoveryClient
@EnableFeignClients
public class ProjectClasseMicroServiceApplication {
	
		
	EtudiantRepository etudiantRepository;
	MembreRepository memberRepository;
	EnseignantChercheurRepository enseignantChercheurRepository;
	MembrePubRepository membrePubRepository;
	
	IMembreService iMemberService;
	
	PublicationProxyService publicationServiceProxy;
	
	public static void main(String[] args) {
		SpringApplication.run(ProjectClasseMicroServiceApplication.class, args);
	}

	/*
		Etudiant etd2=Etudiant.builder()
				.cin("123456")
				.dateInscription(new Date())
				.dateNaissance(new Date())
				.diplome("mastère")
				.encadrant(null)
				.nom("abid")
				.prenom("youssef")
				.sujet("blockhain")
				.email("etd1@gmail.com")
				.firebaseUid("2")
				.build();
		
		
		memberRepository.save(etd1);
		memberRepository.save(etd2);
		
		
	    memberRepository.findAll().forEach(m -> {
	        System.out.println(
	        		"######################" +
	                "\n ID: " + m.getId() +
	                "\n CIN: " + m.getCin() +
	                "\n Nom: " + m.getNom() +
	                "\n Prénom: " + m.getPrenom() +
	                "\n Email: " + m.getEmail() +
	                "\n Photo: " + m.getPhoto()
	            );
	    });;

	    
	    
        System.out.println("===== Testing MemberImpl Service =====");

        // 1️ Add a new member
        Membre m1 = Etudiant.builder().cin("127").nom("Ali23").email("ali@example.com").firebaseUid("3").build();
        System.out.println("yyyyyyyyyyy");
        try {
            iMemberService.addMember(m1);
            System.out.println("Member added: " + m1);
        } catch (IllegalStateException e) {
            System.out.println("Could not add member: " + e.getMessage());
        }

        // 2️ Find a member
        try {
            Membre found = iMemberService.findByCin("127");
            System.out.println("Found member: " + found);
        } catch (IllegalArgumentException e) {
            System.out.println("Find failed: " + e.getMessage());
        }

        // 3️ Update member
        try {
            m1.setNom("Ali Updated");
            iMemberService.updateMember(m1);
            System.out.println("Member updated: " + m1);
        } catch (IllegalArgumentException e) {
            System.out.println("Update failed: " + e.getMessage());
        }

        // 4️ List all members
        System.out.println("All members: " + iMemberService.findAll());

        // 5️ Delete member
        try {
            iMemberService.deleteMember(m1.getId());
            System.out.println("Member deleted.");
        } catch (IllegalArgumentException e) {
            System.out.println("Delete failed: " + e.getMessage());
        }

        // 6️ Assign student to teacher (if they exist in DB)
        try {
            iMemberService.effecterEtudiantEnseignant((long) 123, 2L); // Example IDs
            System.out.println("Student assigned to teacher.");
        } catch (Exception e) {
            System.out.println("Assignment failed: " + e.getMessage());
        }

        // 7️ List students of a teacher
        try {
            EnseignantChercheur ens = EnseignantChercheur.builder().cin("130").build();
            System.out.println("Students supervised by ens ID=1: " +
                    iMemberService.findEtudiantsByEnseignant(ens));
        } catch (Exception e) {
            System.out.println("Fetch students failed: " + e.getMessage());
        }

        System.out.println("===== Test Finished =====");
//        
//        
//        PublicationBean resulatPub = publicationServiceProxy.findPublicationById(1L);
//        
//        System.out.println(resulatPub.getTitre());
//        
        iMemberService.affecterauteurTopublication(1L, 1L);
        iMemberService.affecterauteurTopublication(1L, 2L);
        iMemberService.affecterauteurTopublication(2L, 1L);
        
        iMemberService.affecterMembreToOutil(1L, 1L);
        iMemberService.affecterMembreToOutil(1L, 2L);

        iMemberService.affecterMembreToEvenement(1L, 1L);
        iMemberService.affecterMembreToEvenement(1L, 2L);

		
		
	}*/

}
	

	

