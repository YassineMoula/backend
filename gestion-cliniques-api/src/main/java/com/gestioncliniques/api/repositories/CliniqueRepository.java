package com.gestioncliniques.api.repositories;

import com.gestioncliniques.api.entities.Clinique;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.web.bind.annotation.CrossOrigin;

@RepositoryRestResource(path = "cliniques", collectionResourceRel = "cliniques")
@CrossOrigin(origins = "http://localhost:4200")
public interface CliniqueRepository extends JpaRepository<Clinique, Long> {

    List<Clinique> findByNomCliniqueContainingIgnoreCase(@Param("nom") String nom);

    List<Clinique> findByTypeClinique_Idtype(@Param("idtype") Long idtype);

    boolean existsByTypeClinique_Idtype(Long idtype);
}
