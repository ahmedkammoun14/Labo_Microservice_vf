package tn.enis.Entities;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Membre_Evenement_Id implements Serializable {

    @Column(name = "membre_id")
    private Long membreId;

    @Column(name = "evenement_id")
    private Long evenementId;
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Membre_Evenement_Id)) return false;
        Membre_Evenement_Id that = (Membre_Evenement_Id) o;
        return Objects.equals(membreId, that.membreId) &&
               Objects.equals(evenementId, that.evenementId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(membreId, evenementId);
    }

}
