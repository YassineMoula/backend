package com.gestioncliniques.api.services;

import com.gestioncliniques.api.entities.TypeClinique;
import com.gestioncliniques.api.repositories.CliniqueRepository;
import com.gestioncliniques.api.repositories.TypeCliniqueRepository;
import java.util.List;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class TypeCliniqueService {

    private final TypeCliniqueRepository typeCliniqueRepository;
    private final CliniqueRepository cliniqueRepository;

    public TypeCliniqueService(TypeCliniqueRepository typeCliniqueRepository,
                               CliniqueRepository cliniqueRepository) {
        this.typeCliniqueRepository = typeCliniqueRepository;
        this.cliniqueRepository = cliniqueRepository;
    }

    @Transactional(readOnly = true)
    public List<TypeClinique> getAllTypes() {
        return typeCliniqueRepository.findAll();
    }

    @Transactional(readOnly = true)
    public TypeClinique getType(Long id) {
        return typeCliniqueRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Type de clinique introuvable : " + id));
    }

    public TypeClinique createType(TypeClinique type) {
        type.setIdtype(null);
        return typeCliniqueRepository.save(type);
    }

    public TypeClinique updateType(Long id, TypeClinique changes) {
        TypeClinique type = getType(id);
        type.setNomtype(changes.getNomtype());
        return typeCliniqueRepository.save(type);
    }

    public void deleteType(Long id) {
        TypeClinique type = getType(id);
        if (cliniqueRepository.existsByTypeClinique_Idtype(id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Ce type est encore associe a une ou plusieurs cliniques.");
        }
        try {
            typeCliniqueRepository.delete(type);
        } catch (DataIntegrityViolationException exception) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Ce type ne peut pas etre supprime.", exception);
        }
    }
}
