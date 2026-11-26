package com.gestioncliniques.api.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "types_clinique")
public class TypeClinique {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idtype;

    @NotBlank
    private String nomtype;

    @JsonIgnore
    @OneToMany(mappedBy = "typeClinique")
    private List<Clinique> cliniques = new ArrayList<>();

    public TypeClinique() {
    }

    public TypeClinique(String nomtype) {
        this.nomtype = nomtype;
    }

    public Long getIdtype() {
        return idtype;
    }

    public void setIdtype(Long idtype) {
        this.idtype = idtype;
    }

    public String getNomtype() {
        return nomtype;
    }

    public void setNomtype(String nomtype) {
        this.nomtype = nomtype;
    }

    public List<Clinique> getCliniques() {
        return cliniques;
    }

    public void setCliniques(List<Clinique> cliniques) {
        this.cliniques = cliniques;
    }
}
