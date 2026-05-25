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
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class EnseignantChercheurDTO extends MembreDTO {
    private Date dateInscription;
    private String grade;
    private String etablissement;
    private List<Long> etudiantIds; // Liste des IDs des étudiants encadrés
    
    
	public EnseignantChercheurDTO(Long id, String firebaseUid, String cin, String nom, String prenom,
			Date dateNaissance, String cv, String email, String type, Collection<PublicationBean> pubs,
			Collection<EvenementBean> evts, Collection<OutilBean> outils, Date dateInscription, String grade,
			String etablissement, List<Long> etudiantIds) {
		super(id, firebaseUid, cin, nom, prenom, dateNaissance, cv, email, type, pubs, evts, outils);
		this.dateInscription = dateInscription;
		this.grade = grade;
		this.etablissement = etablissement;
		this.etudiantIds = etudiantIds;
	}
    
}