package tn.enis.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PublicationCreateDTO {
    private String type;
    private String titre;
    private String lien;
    private Date date;
    private String sourcePdf;
    private List<Long> auteurIds;
}