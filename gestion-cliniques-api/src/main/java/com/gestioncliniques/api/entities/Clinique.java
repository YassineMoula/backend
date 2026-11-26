package com.gestioncliniques.api.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

@Entity
@Table(name = "cliniques")
public class Clinique {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idClinique;

    @NotBlank
    private String nomClinique;

    @NotBlank
    private String adresse;

    @NotBlank
    private String telephone;

    @NotNull
    private LocalDate dateCreation;

    @NotNull
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "idtype", nullable = false)
    private TypeClinique typeClinique;

    public Clinique() {
    }

    public Clinique(String nomClinique, String adresse, String telephone,
                    LocalDate dateCreation, TypeClinique typeClinique) {
        this.nomClinique = nomClinique;
        this.adresse = adresse;
        this.telephone = telephone;
        this.dateCreation = dateCreation;
        this.typeClinique = typeClinique;
    }

    public Long getIdClinique() {
        return idClinique;
    }

    public void setIdClinique(Long idClinique) {
        this.idClinique = idClinique;
    }

    public String getNomClinique() {
        return nomClinique;
    }

    public void setNomClinique(String nomClinique) {
        this.nomClinique = nomClinique;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public LocalDate getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
    }

    public TypeClinique getTypeClinique() {
        return typeClinique;
    }

    public void setTypeClinique(TypeClinique typeClinique) {
        this.typeClinique = typeClinique;
    }
}
