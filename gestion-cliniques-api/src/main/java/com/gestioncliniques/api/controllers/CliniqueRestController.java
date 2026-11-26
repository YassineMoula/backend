package com.gestioncliniques.api.controllers;

import com.gestioncliniques.api.entities.Clinique;
import com.gestioncliniques.api.services.CliniqueService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/api/cliniques")
@CrossOrigin(origins = "http://localhost:4200")
public class CliniqueRestController {

    private final CliniqueService cliniqueService;

    public CliniqueRestController(CliniqueService cliniqueService) {
        this.cliniqueService = cliniqueService;
    }

    @GetMapping
    public List<Clinique> getAllCliniques() {
        return cliniqueService.getAllCliniques();
    }

    @GetMapping("/{id}")
    public Clinique getClinique(@PathVariable Long id) {
        return cliniqueService.getClinique(id);
    }

    @GetMapping("/recherche")
    public List<Clinique> searchByName(@RequestParam String nom) {
        return cliniqueService.findByNom(nom);
    }

    @GetMapping("/par-type/{idtype}")
    public List<Clinique> getByType(@PathVariable Long idtype) {
        return cliniqueService.findByType(idtype);
    }

    @PostMapping
    public ResponseEntity<Clinique> createClinique(@Valid @RequestBody Clinique clinique) {
        Clinique created = cliniqueService.createClinique(clinique);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getIdClinique())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public Clinique updateClinique(@PathVariable Long id,
                                   @Valid @RequestBody Clinique clinique) {
        return cliniqueService.updateClinique(id, clinique);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClinique(@PathVariable Long id) {
        cliniqueService.deleteClinique(id);
        return ResponseEntity.noContent().build();
    }
}
