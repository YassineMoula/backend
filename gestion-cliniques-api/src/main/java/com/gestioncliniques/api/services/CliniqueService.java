package com.gestioncliniques.api.services;

import com.gestioncliniques.api.entities.Clinique;
import com.gestioncliniques.api.entities.TypeClinique;
import com.gestioncliniques.api.repositories.CliniqueRepository;
import com.gestioncliniques.api.repositories.TypeCliniqueRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class CliniqueService {

    private final CliniqueRepository cliniqueRepository;
    private final TypeCliniqueRepository typeCliniqueRepository;

    public CliniqueService(CliniqueRepository cliniqueRepository,
                           TypeCliniqueRepository typeCliniqueRepository) {
        this.cliniqueRepository = cliniqueRepository;
        this.typeCliniqueRepository = typeCliniqueRepository;
    }

    @Transactional(readOnly = true)
    public List<Clinique> getAllCliniques() {
        return cliniqueRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Clinique getClinique(Long id) {
        return cliniqueRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Clinique introuvable : " + id));
    }

    @Transactional(readOnly = true)
    public List<Clinique> findByNom(String nom) {
        return cliniqueRepository.findByNomCliniqueContainingIgnoreCase(nom);
    }

    @Transactional(readOnly = true)
    public List<Clinique> findByType(Long idtype) {
        return cliniqueRepository.findByTypeClinique_Idtype(idtype);
    }

    public Clinique createClinique(Clinique clinique) {
        clinique.setIdClinique(null);
        clinique.setTypeClinique(resolveType(clinique.getTypeClinique()));
        return cliniqueRepository.save(clinique);
    }

    public Clinique updateClinique(Long id, Clinique changes) {
        Clinique clinique = getClinique(id);
        clinique.setNomClinique(changes.getNomClinique());
        clinique.setAdresse(changes.getAdresse());
        clinique.setTelephone(changes.getTelephone());
        clinique.setDateCreation(changes.getDateCreation());
        clinique.setTypeClinique(resolveType(changes.getTypeClinique()));
        return cliniqueRepository.save(clinique);
    }

    public void deleteClinique(Long id) {
        Clinique clinique = getClinique(id);
        cliniqueRepository.delete(clinique);
    }

    private TypeClinique resolveType(TypeClinique typeClinique) {
        if (typeClinique == null || typeClinique.getIdtype() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Un typeClinique.idtype valide est requis.");
        }
        return typeCliniqueRepository.findById(typeClinique.getIdtype())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Type de clinique introuvable : " + typeClinique.getIdtype()));
    }
}
