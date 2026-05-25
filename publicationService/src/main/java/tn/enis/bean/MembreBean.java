package tn.enis.bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MembreBean {
    private Long id;
    private String firebaseUid;
    private String cin;
    private String nom;
    private String prenom;
    private String email;
    private String type;
}