package tn.enis.entity;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;

import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;
import tn.enis.bean.MembreBean;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)

@Getter @Setter

@NoArgsConstructor 
@AllArgsConstructor
//@RequiredArgsConstructor
public class Outil implements Serializable {
	 @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	 	private String nom;
	    @Temporal(TemporalType.DATE)
	    private Date date;
	    private String source;
	    
	    @Transient
	    private Collection<MembreBean> createurs; 

	 
	

}
