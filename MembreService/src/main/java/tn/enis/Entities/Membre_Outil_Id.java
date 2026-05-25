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
public class Membre_Outil_Id implements Serializable {

    @Column(name = "membre_id")
    private Long membreId;

    @Column(name = "outil_id")
    private Long outilId;

    // equals() + hashCode()
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Membre_Outil_Id)) return false;
        Membre_Outil_Id that = (Membre_Outil_Id) o;
        return Objects.equals(membreId, that.membreId) &&
               Objects.equals(outilId, that.outilId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(membreId, outilId);
    }
}