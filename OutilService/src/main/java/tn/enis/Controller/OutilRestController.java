package tn.enis.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lombok.AllArgsConstructor;
import tn.enis.entity.Outil;
import tn.enis.service.IOutilService;

@RestController
@AllArgsConstructor
@RequestMapping("/outils")


public class OutilRestController {
	IOutilService outilService;

    @GetMapping("")
    public List<Outil> getAllOutils() {
        return outilService.findAllOutils();
    }

    @GetMapping("/{id}")
    public Outil getOutilById(@PathVariable("id") Long id) {
        return outilService.findOutil(id);
    }

    @GetMapping("/search/source")
    public List<Outil> searchBySource(@RequestParam("mc") String mc) {
        return outilService.chercherParSource(mc);
    }

   

    @PostMapping("/outils")
    public Outil addOutil(@RequestBody Outil o) {
        return outilService.saveOutil(o);
    }

    @PutMapping("/{id}")
    public Outil updateOutil(@PathVariable("id") Long id, @RequestBody Outil o) {
        o.setId(id);
        return outilService.updateOutil(o);
    }

    @DeleteMapping("/{id}")
    public void deleteOutil(@PathVariable("id") Long id) {
        outilService.deleteOutil(id);
    }
    
    @GetMapping("/full")
    public ResponseEntity<List<Outil>> getAllOutilsWithAuthors() {
        List<Outil> outilList = outilService.findAllOutilsWithAuthors();
        return ResponseEntity.ok(outilList);
    }
    
    @GetMapping("/{id}/full")
    public ResponseEntity<Outil> getOutilsnWithAuthors(@PathVariable Long id) {
        try {
        	Outil outil = outilService.getOutilWithAuthors(id);
            return ResponseEntity.ok(outil);
        } catch (RuntimeException e) {
        	System.out.println(e);
            return ResponseEntity.notFound().build();
        }
    }
    

}
