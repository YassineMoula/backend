package com.gestioncliniques.api.config;

import com.gestioncliniques.api.entities.TypeClinique;
import com.gestioncliniques.api.repositories.CliniqueRepository;
import org.springframework.data.rest.core.annotation.HandleBeforeDelete;
import org.springframework.data.rest.core.annotation.RepositoryEventHandler;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Component
@RepositoryEventHandler(TypeClinique.class)
public class TypeCliniqueEventHandler {

    private final CliniqueRepository cliniqueRepository;

    public TypeCliniqueEventHandler(CliniqueRepository cliniqueRepository) {
        this.cliniqueRepository = cliniqueRepository;
    }

    @HandleBeforeDelete
    public void preventDeletingUsedType(TypeClinique type) {
        if (cliniqueRepository.existsByTypeClinique_Idtype(type.getIdtype())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Ce type est encore associe a une ou plusieurs cliniques.");
        }
    }
}
