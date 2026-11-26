package com.gestioncliniques.api.controllers;

import com.gestioncliniques.api.entities.TypeClinique;
import com.gestioncliniques.api.services.TypeCliniqueService;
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
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/api/types-cliniques")
@CrossOrigin(origins = "http://localhost:4200")
public class TypeCliniqueRestController {

    private final TypeCliniqueService typeCliniqueService;

    public TypeCliniqueRestController(TypeCliniqueService typeCliniqueService) {
        this.typeCliniqueService = typeCliniqueService;
    }

    @GetMapping
    public List<TypeClinique> getAllTypes() {
        return typeCliniqueService.getAllTypes();
    }

    @GetMapping("/{id}")
    public TypeClinique getType(@PathVariable Long id) {
        return typeCliniqueService.getType(id);
    }

    @PostMapping
    public ResponseEntity<TypeClinique> createType(@Valid @RequestBody TypeClinique type) {
        TypeClinique created = typeCliniqueService.createType(type);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getIdtype())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public TypeClinique updateType(@PathVariable Long id,
                                   @Valid @RequestBody TypeClinique type) {
        return typeCliniqueService.updateType(id, type);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteType(@PathVariable Long id) {
        typeCliniqueService.deleteType(id);
        return ResponseEntity.noContent().build();
    }
}
