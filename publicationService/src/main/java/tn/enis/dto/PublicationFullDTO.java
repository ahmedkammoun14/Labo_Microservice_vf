package tn.enis.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tn.enis.bean.MembreBean;

import java.util.Date;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PublicationFullDTO {
    private Long id;
    private String type;
    private String titre;
    private String lien;
    private Date date;
    private String sourcePdf;
    private Date createdAt;
    private Date updatedAt;
    private List<MembreBean> auteurs; // Liste complète des auteurs
    
}