package tn.enis.Bean;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

import java.util.Date;

@Data
public class EvenementBean {
	private Long id;
	private String titre;
	@Temporal(TemporalType.DATE)
	private Date dateDebut; // peut être null pour éviter DecodeException
	@Temporal(TemporalType.DATE)
	private Date dateFin; // peut être null pour éviter DecodeException
	private String lieu;
}
