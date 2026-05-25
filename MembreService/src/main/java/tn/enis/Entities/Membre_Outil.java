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
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Membre_Outil {

	@EmbeddedId
	private Membre_Outil_Id id;

	@ManyToOne
	@MapsId("membreId") // Maps to membre_id in the composite key
	@JoinColumn(name = "membre_id")
	private Membre membre;

	// Outil ID is stored in the composite key
	// Actual Outil data comes from the Outil microservice

}
