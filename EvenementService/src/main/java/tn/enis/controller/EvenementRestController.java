package tn.enis.controller;



import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import lombok.AllArgsConstructor;
import tn.enis.entities.Evenement;
import tn.enis.service.IEvenementService;

@RestController
@RequestMapping("/evenements")
@AllArgsConstructor
public class EvenementRestController {

    private final IEvenementService evenementService;

    @GetMapping("")
    public List<Evenement> findEvenements() {
        return evenementService.findAllEvenements();
    }

    @GetMapping("/{id}")
    public Evenement findEvenement(@PathVariable Long id) {
        return evenementService.findEvenement(id);
    }

    @PostMapping
    public Evenement addEvenement(@RequestBody Evenement ev) {
        // ev.organisateurId doit être fourni dans le JSON
        return evenementService.saveEvenement(ev);
    }

    @PutMapping("/{id}")
    public Evenement updateEvenement(@PathVariable Long id, @RequestBody Evenement ev) {
        ev.setId(id);
        return evenementService.updateEvenement(ev);
    }

    @DeleteMapping("/{id}")
    public void deleteEvenement(@PathVariable Long id) {
        evenementService.deleteEvenement(id);
    }
    
    @GetMapping("/full")
    public ResponseEntity<List<Evenement>> getAllEvenementsWithAuthors() {
        List<Evenement> outilList = evenementService.findAllEvenementsWithAuthors();
        return ResponseEntity.ok(outilList);
    }
    
    @GetMapping("/{id}/full")
    public ResponseEntity<Evenement> getEvenementsnWithAuthors(@PathVariable Long id) {
        try {
        	Evenement outil = evenementService.getEvenementWithAuthors(id);
            return ResponseEntity.ok(outil);
        } catch (RuntimeException e) {
        	System.out.println(e);
            return ResponseEntity.notFound().build();
        }
    }
    
}
