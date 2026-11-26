package com.gestioncliniques.api.repositories;

import com.gestioncliniques.api.entities.TypeClinique;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.web.bind.annotation.CrossOrigin;

@RepositoryRestResource(path = "types-cliniques", collectionResourceRel = "typesCliniques")
@CrossOrigin(origins = "http://localhost:4200")
public interface TypeCliniqueRepository extends JpaRepository<TypeClinique, Long> {
}
