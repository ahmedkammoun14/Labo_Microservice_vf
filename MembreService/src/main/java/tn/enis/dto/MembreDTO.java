package tn.enis.dto;

import java.util.Collection;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tn.enis.Bean.EvenementBean;
import tn.enis.Bean.OutilBean;
import tn.enis.Bean.PublicationBean;

@Data
@NoArgsConstructor
@AllArgsConstructor
public abstract class MembreDTO {
    private Long id;
    private String firebaseUid;
    private String cin;
    private String nom;
    private String prenom;
    private Date dateNaissance;
    private String cv;
    private String email;
    private String type; // "etd" ou "ens"
    private Collection<PublicationBean> pubs;
    private Collection<EvenementBean> evts;
    private Collection<OutilBean> outils;
}