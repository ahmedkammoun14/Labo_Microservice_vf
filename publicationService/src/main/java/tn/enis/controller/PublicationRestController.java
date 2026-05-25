package tn.enis.controller;



import lombok.AllArgsConstructor;

import org.springframework.core.io.Resource;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.ws.rs.core.HttpHeaders;
import tn.enis.dto.*;
import tn.enis.service.FileStorageService;
import tn.enis.service.IPublicationService;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/publications")

@AllArgsConstructor
public class PublicationRestController {
    
    private final IPublicationService publicationService;
    private final FileStorageService fileStorageService;
    
    // ============== CRUD de base ==============
    
    /**
     * Créer une nouvelle publication
     */
    @PostMapping
    public ResponseEntity<PublicationDTO> createPublication(
        @RequestBody PublicationCreateDTO createDTO
    ) {
        try {
            PublicationDTO created = publicationService.createPublication(createDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    /**
     * Obtenir toutes les publications
     */
    @GetMapping
    public ResponseEntity<List<PublicationDTO>> getAllPublications() {
        List<PublicationDTO> publications = publicationService.findAllPublications();
        return ResponseEntity.ok(publications);
    }
    
    /**
     * Obtenir toutes les publications avec détails des auteurs
     */
    
    
    @GetMapping("/full")
    public ResponseEntity<List<PublicationFullDTO>> getAllPublicationsWithAuthors() {
        List<PublicationFullDTO> publications = publicationService.findAllPublicationsWithAuthors();
        return ResponseEntity.ok(publications);
    }
    
    
    
    /**
     * Obtenir une publication par ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<PublicationDTO> getPublicationById(@PathVariable Long id) {
        try {
            PublicationDTO publication = publicationService.findPublicationById(id);
            return ResponseEntity.ok(publication);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Obtenir une publication avec détails des auteurs
     */
    @GetMapping("/{id}/full")
    public ResponseEntity<PublicationFullDTO> getPublicationWithAuthors(@PathVariable Long id) {
        try {
            PublicationFullDTO publication = publicationService.getPublicationWithAuthors(id);
            return ResponseEntity.ok(publication);
        } catch (RuntimeException e) {
        	System.out.println(e);
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Mettre à jour une publication
     */
    @PutMapping("/{id}")
    public ResponseEntity<PublicationDTO> updatePublication(
        @PathVariable Long id,
        @RequestBody PublicationCreateDTO updateDTO
    ) {
        try {
            PublicationDTO updated = publicationService.updatePublication(id, updateDTO);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    /**
     * Supprimer une publication
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePublication(@PathVariable Long id) {
        try {
            publicationService.deletePublication(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    // ============== Recherches spécifiques ==============
    
    /**
     * Rechercher publications par type
     */
    @GetMapping("/search/type/{type}")
    public ResponseEntity<List<PublicationDTO>> getPublicationsByType(@PathVariable String type) {
        List<PublicationDTO> publications = publicationService.findPublicationsByType(type);
        return ResponseEntity.ok(publications);
    }
    
    /**
     * Rechercher publications par titre
     */
    @GetMapping("/search/titre")
    public ResponseEntity<List<PublicationDTO>> getPublicationsByTitre(
        @RequestParam String titre
    ) {
        List<PublicationDTO> publications = publicationService.findPublicationsByTitre(titre);
        return ResponseEntity.ok(publications);
    }
    
    /**
     * Rechercher publications par date
     */
    @GetMapping("/search/date")
    public ResponseEntity<List<PublicationDTO>> getPublicationsByDate(
        @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date date
    ) {
        List<PublicationDTO> publications = publicationService.findPublicationsByDate(date);
        return ResponseEntity.ok(publications);
    }
    
    /**
     * Rechercher publications par plage de dates
     */
    @GetMapping("/search/daterange")
    public ResponseEntity<List<PublicationDTO>> getPublicationsByDateRange(
        @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date startDate,
        @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date endDate
    ) {
        List<PublicationDTO> publications = publicationService.findPublicationsByDateRange(startDate, endDate);
        return ResponseEntity.ok(publications);
    }
    
    /**
     * Obtenir les publications récentes (X derniers jours)
     */
    @GetMapping("/recent")
    public ResponseEntity<List<PublicationDTO>> getRecentPublications(
        @RequestParam(defaultValue = "30") int days
    ) {
        List<PublicationDTO> publications = publicationService.findRecentPublications(days);
        return ResponseEntity.ok(publications);
    }
    
 
    
 
    
    
    // ============== Statistiques ==============
    
    /**
     * Compter publications par type
     */
    @GetMapping("/stats/type/{type}/count")
    public ResponseEntity<Long> countPublicationsByType(@PathVariable String type) {
        Long count = publicationService.countPublicationsByType(type);
        return ResponseEntity.ok(count);
    }
    
    /**
     * Compter total des publications
     */
    @GetMapping("/stats/total")
    public ResponseEntity<Long> countTotalPublications() {
        Long count = publicationService.countTotalPublications();
        return ResponseEntity.ok(count);
    }
    
    
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<PublicationDTO> createPublicationWithFile(
        @RequestParam("type") String type,
        @RequestParam("titre") String titre,
        @RequestParam("lien") String lien,
        @RequestParam("date") @DateTimeFormat(pattern = "yyyy-MM-dd") Date date,
        @RequestParam("auteurIds") List<Long> auteurIds,
        @RequestParam(value = "pdfFile", required = false) MultipartFile pdfFile
    ) {
        try {
            PublicationCreateDTO createDTO = new PublicationCreateDTO();
            createDTO.setType(type);
            createDTO.setTitre(titre);
            createDTO.setLien(lien);
            createDTO.setDate(date);
            createDTO.setAuteurIds(auteurIds);
            
            // Handle PDF upload if provided
            if (pdfFile != null && !pdfFile.isEmpty()) {
                String pdfUrl = fileStorageService.storePdfFile(pdfFile, titre);
                createDTO.setSourcePdf(pdfUrl);
            }
            
            PublicationDTO created = publicationService.createPublication(createDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<PublicationDTO> updatePublicationWithFile(
        @PathVariable Long id,
        @RequestParam("type") String type,
        @RequestParam("titre") String titre,
        @RequestParam("lien") String lien,
        @RequestParam("date") @DateTimeFormat(pattern = "yyyy-MM-dd") Date date,
        @RequestParam("auteurIds") List<Long> auteurIds,
        @RequestParam(value = "pdfFile", required = false) MultipartFile pdfFile,
        @RequestParam(value = "sourcePdf", required = false) String sourcePdf
    ) {
        try {
            PublicationCreateDTO updateDTO = new PublicationCreateDTO();
            updateDTO.setType(type);
            updateDTO.setTitre(titre);
            updateDTO.setLien(lien);
            updateDTO.setDate(date);
            updateDTO.setAuteurIds(auteurIds);
            
            // Handle PDF upload if new file provided
            if (pdfFile != null && !pdfFile.isEmpty()) {
                String pdfUrl = fileStorageService.storePdfFile(pdfFile, titre);
                updateDTO.setSourcePdf(pdfUrl);
            } else if (sourcePdf != null) {
                // Keep existing PDF
                updateDTO.setSourcePdf(sourcePdf);
            }
            
            PublicationDTO updated = publicationService.updatePublication(id, updateDTO);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    
    @GetMapping("/{id}/cv/download")
    public ResponseEntity<Resource> downloadCV(@PathVariable Long id) {
        try {
            PublicationDTO publication = publicationService.findPublicationById(id);
            
            if (publication == null || publication.getSourcePdf() == null) {
                return ResponseEntity.notFound().build();
            }
            
            Resource resource = fileStorageService.loadFileAsResource(publication.getSourcePdf());
            
            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_PDF)
                    .header(HttpHeaders.CONTENT_DISPOSITION, 
                            "attachment; filename=\"" + publication.getTitre() + "_" + publication.getType() + "_Publication.pdf\"")
                    .body(resource);
                    
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}