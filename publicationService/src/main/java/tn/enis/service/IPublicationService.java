package tn.enis.service;

import tn.enis.dto.*;
import java.util.Date;
import java.util.List;

public interface IPublicationService {
    
    // CRUD de base
    PublicationDTO createPublication(PublicationCreateDTO createDTO);
    PublicationDTO updatePublication(Long id, PublicationCreateDTO updateDTO);
    void deletePublication(Long id);
    PublicationDTO findPublicationById(Long id);
    List<PublicationDTO> findAllPublications();
    
    
    // Recherches spécifiques
    List<PublicationDTO> findPublicationsByType(String type);
    List<PublicationDTO> findPublicationsByTitre(String titre);
    List<PublicationDTO> findPublicationsByDate(Date date);
    List<PublicationDTO> findPublicationsByDateRange(Date startDate, Date endDate);
    List<PublicationDTO> findRecentPublications(int days);
    
   
    // Statistiques
    Long countPublicationsByType(String type);
    Long countTotalPublications();
    
    
	PublicationFullDTO getPublicationWithAuthors(Long publicationId);
	List<PublicationFullDTO> findAllPublicationsWithAuthors();
}