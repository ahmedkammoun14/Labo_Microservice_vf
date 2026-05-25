package tn.enis.Entities;

import java.util.Collection;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@DiscriminatorValue("etd")
@Getter @Setter
@NoArgsConstructor
public class Etudiant extends Membre {
    @Temporal(TemporalType.DATE)
    private Date dateInscription;
    
    private String diplome;
    private String sujet;
    
    @ManyToOne
    @JoinColumn(name = "encadrant_id")
    @JsonIgnoreProperties("etudiants")
    private EnseignantChercheur encadrant;

	@Builder
	public Etudiant(Long id, String firebaseUid, String cin, String nom, String prenom, Date dateNaissance,
			byte[] photo, String cv, String email, Date createdAt, Date updatedAt, Collection<PublicationBean> pubs,
			Collection<EvenementBean> evts, Collection<OutilBean> outils, Date dateInscription, String diplome,
			String sujet, EnseignantChercheur encadrant) {
		super(id, firebaseUid, cin, nom, prenom, dateNaissance, photo, cv, email, createdAt, updatedAt, pubs, evts,
				outils);
		this.dateInscription = dateInscription;
		this.diplome = diplome;
		this.sujet = sujet;
		this.encadrant = encadrant;
	}

    
}
