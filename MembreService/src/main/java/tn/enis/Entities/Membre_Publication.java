package tn.enis.Entities;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class Membre_Publication {
    @EmbeddedId
    private Membre_Pub_Id id;
    
    @ManyToOne // Many Membre_Publication rows can reference one Membre
    @MapsId("auteurId") // Maps this field to the auteur_id column in the database
    @JoinColumn(name = "auteur_id")  //Tells JPA: “The auteur_id column is part of the composite primary key”
    private Membre auteur;
    
    // Publication ID is stored in the composite key
    // Actual Publication data comes from Publication microservice
}
