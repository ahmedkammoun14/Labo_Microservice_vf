package tn.enis.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import tn.enis.Bean.EvenementBean;
import tn.enis.Bean.OutilBean;
import tn.enis.Bean.PublicationBean;

import java.util.Collection;
import java.util.Date;
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class EtudiantDTO extends MembreDTO {
    private Date dateInscription;
    private String diplome;
    private String sujet;
    private Long encadrantId;
    private EnseignantChercheurDTO encadrant; // Pour les réponses complètes
    
	public EtudiantDTO(Long id, String firebaseUid, String cin, String nom, String prenom, Date dateNaissance,
			String cv, String email, String type, Collection<PublicationBean> pubs, Collection<EvenementBean> evts,
			Collection<OutilBean> outils, Date dateInscription, String diplome, String sujet, Long encadrantId,
			EnseignantChercheurDTO encadrant) {
		super(id, firebaseUid, cin, nom, prenom, dateNaissance, cv, email, type, pubs, evts, outils);
		this.dateInscription = dateInscription;
		this.diplome = diplome;
		this.sujet = sujet;
		this.encadrantId = encadrantId;
		this.encadrant = encadrant;
	}
    
    
}