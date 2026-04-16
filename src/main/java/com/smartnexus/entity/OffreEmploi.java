package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing job offers.
 * Corresponds to the 'offre_emploi' table.
 */
public class OffreEmploi {
    private int id;
    private String poste;
    private String description;
    private String departement;
    private String lieu;
    private String typeContrat;
    private String statut;
    private LocalDateTime datePublication;
    private LocalDateTime dateLimite;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String salaire;
    private String exigences;
    private String avantages;

    public OffreEmploi() {}

    public OffreEmploi(int id, String poste, String description, String departement, String lieu,
                      String typeContrat, String statut, LocalDateTime datePublication,
                      LocalDateTime dateLimite, LocalDateTime createdAt, LocalDateTime updatedAt,
                      String salaire, String exigences, String avantages) {
        this.id = id;
        this.poste = poste;
        this.description = description;
        this.departement = departement;
        this.lieu = lieu;
        this.typeContrat = typeContrat;
        this.statut = statut;
        this.datePublication = datePublication;
        this.dateLimite = dateLimite;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.salaire = salaire;
        this.exigences = exigences;
        this.avantages = avantages;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPoste() {
        return poste;
    }

    public void setPoste(String poste) {
        this.poste = poste;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDepartement() {
        return departement;
    }

    public void setDepartement(String departement) {
        this.departement = departement;
    }

    public String getLieu() {
        return lieu;
    }

    public void setLieu(String lieu) {
        this.lieu = lieu;
    }

    public String getTypeContrat() {
        return typeContrat;
    }

    public void setTypeContrat(String typeContrat) {
        this.typeContrat = typeContrat;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public LocalDateTime getDatePublication() {
        return datePublication;
    }

    public void setDatePublication(LocalDateTime datePublication) {
        this.datePublication = datePublication;
    }

    public LocalDateTime getDateLimite() {
        return dateLimite;
    }

    public void setDateLimite(LocalDateTime dateLimite) {
        this.dateLimite = dateLimite;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getSalaire() {
        return salaire;
    }

    public void setSalaire(String salaire) {
        this.salaire = salaire;
    }

    public String getExigences() {
        return exigences;
    }

    public void setExigences(String exigences) {
        this.exigences = exigences;
    }

    public String getAvantages() {
        return avantages;
    }

    public void setAvantages(String avantages) {
        this.avantages = avantages;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        OffreEmploi that = (OffreEmploi) o;
        return id == that.id &&
                Objects.equals(poste, that.poste) &&
                Objects.equals(description, that.description) &&
                Objects.equals(departement, that.departement) &&
                Objects.equals(lieu, that.lieu) &&
                Objects.equals(typeContrat, that.typeContrat) &&
                Objects.equals(statut, that.statut) &&
                Objects.equals(datePublication, that.datePublication) &&
                Objects.equals(dateLimite, that.dateLimite) &&
                Objects.equals(createdAt, that.createdAt) &&
                Objects.equals(updatedAt, that.updatedAt) &&
                Objects.equals(salaire, that.salaire) &&
                Objects.equals(exigences, that.exigences) &&
                Objects.equals(avantages, that.avantages);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, poste, description, departement, lieu, typeContrat, statut, datePublication, dateLimite, createdAt, updatedAt, salaire, exigences, avantages);
    }

    @Override
    public String toString() {
        return "OffreEmploi{" +
                "id=" + id +
                ", poste='" + poste + '\'' +
                ", description='" + description + '\'' +
                ", departement='" + departement + '\'' +
                ", lieu='" + lieu + '\'' +
                ", typeContrat='" + typeContrat + '\'' +
                ", statut='" + statut + '\'' +
                ", datePublication=" + datePublication +
                ", dateLimite=" + dateLimite +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", salaire='" + salaire + '\'' +
                ", exigences='" + exigences + '\'' +
                ", avantages='" + avantages + '\'' +
                '}';
    }
}
