package tn.enis.Entities;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Membre_Pub_Id implements Serializable {

    @Column(name = "auteur_id")
    private Long auteurId;

    @Column(name = "publication_id")
    private Long publicationId;

    // equals() + hashCode()
}
