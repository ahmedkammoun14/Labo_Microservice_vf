package tn.enis.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PublicationDTO {
    private Long id;
    private String type;
    private String titre;
    private String lien;
    private Date date;
    private String sourcePdf;
    private Date createdAt;
    private Date updatedAt;
    private List<Long> auteurIds;
}