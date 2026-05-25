package tn.enis.service;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.AllArgsConstructor;
import tn.enis.DAO.PublicationRepository;
import tn.enis.Entity.Publication;
import tn.enis.bean.MembreBean;
import tn.enis.dto.PublicationCreateDTO;
import tn.enis.dto.PublicationDTO;
import tn.enis.dto.PublicationFullDTO;
import tn.enis.mapper.PublicationMapper;
import tn.enis.proxy.MemberProxyService;

@Service
@AllArgsConstructor
public class PublicationServiceImpl implements IPublicationService {
    
    private final PublicationRepository publicationRepository;
    private final PublicationMapper publicationMapper;
    private final MemberProxyService memberProxyService;
    
    // ============== CRUD de base ==============
    
    @Override
    @Transactional
    public PublicationDTO createPublication(PublicationCreateDTO createDTO) {
        if (createDTO == null) {
            throw new IllegalArgumentException("Les données de publication ne peuvent pas être nulles");
        }
        
        if (createDTO.getTitre() == null || createDTO.getTitre().trim().isEmpty()) {
            throw new IllegalArgumentException("Le titre est obligatoire");
        }
        
        Publication publication = publicationMapper.toEntityFromCreateDTO(createDTO);
        publication.setCreatedAt(new Date());
        publication.setUpdatedAt(new Date());
        
        Publication saved = publicationRepository.save(publication);
        return publicationMapper.toDTO(saved);
    }
    
    @Override
    @Transactional
    public PublicationDTO updatePublication(Long id, PublicationCreateDTO updateDTO) {
        Publication publication = publicationRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Publication non trouvée avec l'id: " + id));
        
        publicationMapper.updateEntityFromDTO(publication, updateDTO);
        publication.setUpdatedAt(new Date());
        
        Publication updated = publicationRepository.save(publication);
        return publicationMapper.toDTO(updated);
    }
    
    @Override
    @Transactional
    public void deletePublication(Long id) {
        if (!publicationRepository.existsById(id)) {
            throw new RuntimeException("Publication non trouvée avec l'id: " + id);
        }
        publicationRepository.deleteById(id);
    }
    
    @Override
    public PublicationDTO findPublicationById(Long id) {
        Publication publication = publicationRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Publication non trouvée avec l'id: " + id));
        return publicationMapper.toDTO(publication);
    }
    
    @Override
    public List<PublicationDTO> findAllPublications() {
        return publicationRepository.findAll().stream()
            .map(publicationMapper::toDTO)
            .collect(Collectors.toList());
    }
    
    
    
    // ============== Recherches spécifiques ==============
    
    @Override
    public List<PublicationDTO> findPublicationsByType(String type) {
        return publicationRepository.findByType(type).stream()
            .map(publicationMapper::toDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<PublicationDTO> findPublicationsByTitre(String titre) {
        return publicationRepository.findByTitreContainingIgnoreCase(titre).stream()
            .map(publicationMapper::toDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<PublicationDTO> findPublicationsByDate(Date date) {
        return publicationRepository.findByDate(date).stream()
            .map(publicationMapper::toDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<PublicationDTO> findPublicationsByDateRange(Date startDate, Date endDate) {
        return publicationRepository.findByDateBetween(startDate, endDate).stream()
            .map(publicationMapper::toDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<PublicationDTO> findRecentPublications(int days) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_MONTH, -days);
        Date startDate = calendar.getTime();
        
        return publicationRepository.findRecentPublications(startDate).stream()
            .map(publicationMapper::toDTO)
            .collect(Collectors.toList());
    }
    
   
    // ============== Statistiques ==============
    
    @Override
    public Long countPublicationsByType(String type) {
        return publicationRepository.countByType(type);
    }
    
    @Override
    public Long countTotalPublications() {
        return publicationRepository.count();
    }
    
    
    public List<MembreBean> getAuthorsByPublication(Long publicationId) {
        
        // Call Membre-Service via Feign
        List<MembreBean> auteurs = memberProxyService.getAuteursByPublication(publicationId);
        
        return auteurs;
    }
    
    @Override
    public PublicationFullDTO getPublicationWithAuthors(Long publicationId) {
        // 1. Fetch the publication
        Publication publication = publicationRepository.findById(publicationId)
                .orElseThrow(() -> new RuntimeException("Publication not found with id: " + publicationId));

        // 2. Fetch the authors from Membre-Service via Feign
        List<MembreBean> auteurs = memberProxyService.getAuteursByPublication(publicationId);

        // 3. Map data to the DTO
        PublicationFullDTO dto = new PublicationFullDTO();
        dto.setId(publication.getId());
        dto.setTitre(publication.getTitre());
        dto.setType(publication.getType());
        dto.setDate(publication.getDate());
        dto.setSourcePdf(publication.getSourcePdf());
        dto.setLien(publication.getLien());
        dto.setCreatedAt(publication.getCreatedAt());
        dto.setUpdatedAt(publication.getUpdatedAt());
        dto.setAuteurs(auteurs);

        return dto;
    }

    @Override
    public List<PublicationFullDTO> findAllPublicationsWithAuthors() {

        // 1. Fetch all publications
        List<Publication> publications = publicationRepository.findAll();

        // 2. Map each publication to PublicationFullDTO with authors
        return publications.stream().map(publication -> {

            // Fetch authors from Membre-Service via Feign
            List<MembreBean> auteurs =
                    memberProxyService.getAuteursByPublication(publication.getId());

            // Map to DTO
            PublicationFullDTO dto = new PublicationFullDTO();
            dto.setId(publication.getId());
            dto.setTitre(publication.getTitre());
            dto.setType(publication.getType());
            dto.setDate(publication.getDate());
            dto.setSourcePdf(publication.getSourcePdf());
            dto.setLien(publication.getLien());
            dto.setCreatedAt(publication.getCreatedAt());
            dto.setUpdatedAt(publication.getUpdatedAt());
            dto.setAuteurs(auteurs);

            return dto;

        }).collect(Collectors.toList());
    }

    
}