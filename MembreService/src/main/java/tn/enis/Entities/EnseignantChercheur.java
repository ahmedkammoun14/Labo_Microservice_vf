package tn.enis.Entities;

import java.util.Collection;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.enis.Bean.EvenementBean;
import tn.enis.Bean.OutilBean;
import tn.enis.Bean.PublicationBean;
@Entity
@DiscriminatorValue("ens")
@Getter @Setter
@NoArgsConstructor
public class EnseignantChercheur extends Membre {
    @Temporal(TemporalType.DATE)
    private Date dateInscription;
    
    private String grade;
    private String etablissement;
    

	@OneToMany(mappedBy = "encadrant")
	@JsonIgnoreProperties("encadrant")
    private List<Etudiant> etudiants;

	@Builder
	public EnseignantChercheur(Long id, String firebaseUid, String cin, String nom, String prenom, Date dateNaissance,
			byte[] photo, String cv, String email, Date createdAt, Date updatedAt, Collection<PublicationBean> pubs,
			Collection<EvenementBean> evts, Collection<OutilBean> outils, Date dateInscription, String grade,
			String etablissement, List<Etudiant> etudiants) {
		super(id, firebaseUid, cin, nom, prenom, dateNaissance, photo, cv, email, createdAt, updatedAt, pubs, evts,
				outils);
		this.dateInscription = dateInscription;
		this.grade = grade;
		this.etablissement = etablissement;
		this.etudiants = etudiants;
	}

	
}