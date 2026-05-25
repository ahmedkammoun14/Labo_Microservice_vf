package tn.enis.mapper;

import org.springframework.stereotype.Component;
import tn.enis.Entity.Publication;
import tn.enis.dto.PublicationCreateDTO;
import tn.enis.dto.PublicationDTO;

import java.util.Date;

@Component
public class PublicationMapper {
    
    public PublicationDTO toDTO(Publication publication) {
        if (publication == null) {
            return null;
        }
        
        PublicationDTO dto = new PublicationDTO();
        dto.setId(publication.getId());
        dto.setType(publication.getType());
        dto.setTitre(publication.getTitre());
        dto.setLien(publication.getLien());
        dto.setDate(publication.getDate());
        dto.setSourcePdf(publication.getSourcePdf());
        dto.setCreatedAt(publication.getCreatedAt());
        dto.setUpdatedAt(publication.getUpdatedAt());
        
        return dto;
    }
    
    public Publication toEntity(PublicationDTO dto) {
        if (dto == null) {
            return null;
        }
        
        Publication publication = new Publication();
        publication.setId(dto.getId());
        publication.setType(dto.getType());
        publication.setTitre(dto.getTitre());
        publication.setLien(dto.getLien());
        publication.setDate(dto.getDate());
        publication.setSourcePdf(dto.getSourcePdf());
        publication.setCreatedAt(dto.getCreatedAt());
        publication.setUpdatedAt(dto.getUpdatedAt());
        
        return publication;
    }
    
    public Publication toEntityFromCreateDTO(PublicationCreateDTO createDTO) {
        if (createDTO == null) {
            return null;
        }
        
        Publication publication = new Publication();
        publication.setType(createDTO.getType());
        publication.setTitre(createDTO.getTitre());
        publication.setLien(createDTO.getLien());
        publication.setDate(createDTO.getDate());
        publication.setSourcePdf(createDTO.getSourcePdf());
        publication.setCreatedAt(new Date());
        publication.setUpdatedAt(new Date());
        
        return publication;
    }
    
    public void updateEntityFromDTO(Publication publication, PublicationCreateDTO dto) {
        if (publication == null || dto == null) {
            return;
        }
        
        publication.setType(dto.getType());
        publication.setTitre(dto.getTitre());
        publication.setLien(dto.getLien());
        publication.setDate(dto.getDate());
        publication.setSourcePdf(dto.getSourcePdf());
        publication.setUpdatedAt(new Date());
    }
}