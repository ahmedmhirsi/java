package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing training/formation programs.
 * Corresponds to the 'formation' table.
 */
public class Formation {
    private int id;
    private String titre;
    private String description;
    private String niveau;
    private String duree;
    private String type;
    private String statut;
    private LocalDateTime dateDebut;
    private LocalDateTime dateFin;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String formateur;
    private Integer capaciteMax;
    private String prerequis;

    public Formation() {}

    public Formation(int id, String titre, String description, String niveau, String duree,
                    String type, String statut, LocalDateTime dateDebut, LocalDateTime dateFin,
                    LocalDateTime createdAt, LocalDateTime updatedAt, String formateur,
                    Integer capaciteMax, String prerequis) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.niveau = niveau;
        this.duree = duree;
        this.type = type;
        this.statut = statut;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.formateur = formateur;
        this.capaciteMax = capaciteMax;
        this.prerequis = prerequis;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getNiveau() {
        return niveau;
    }

    public void setNiveau(String niveau) {
        this.niveau = niveau;
    }

    public String getDuree() {
        return duree;
    }

    public void setDuree(String duree) {
        this.duree = duree;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public LocalDateTime getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDateTime dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDateTime getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDateTime dateFin) {
        this.dateFin = dateFin;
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

    public String getFormateur() {
        return formateur;
    }

    public void setFormateur(String formateur) {
        this.formateur = formateur;
    }

    public Integer getCapaciteMax() {
        return capaciteMax;
    }

    public void setCapaciteMax(Integer capaciteMax) {
        this.capaciteMax = capaciteMax;
    }

    public String getPrerequis() {
        return prerequis;
    }

    public void setPrerequis(String prerequis) {
        this.prerequis = prerequis;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Formation that = (Formation) o;
        return id == that.id &&
                Objects.equals(titre, that.titre) &&
                Objects.equals(description, that.description) &&
                Objects.equals(niveau, that.niveau) &&
                Objects.equals(duree, that.duree) &&
                Objects.equals(type, that.type) &&
                Objects.equals(statut, that.statut) &&
                Objects.equals(dateDebut, that.dateDebut) &&
                Objects.equals(dateFin, that.dateFin) &&
                Objects.equals(createdAt, that.createdAt) &&
                Objects.equals(updatedAt, that.updatedAt) &&
                Objects.equals(formateur, that.formateur) &&
                Objects.equals(capaciteMax, that.capaciteMax) &&
                Objects.equals(prerequis, that.prerequis);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, titre, description, niveau, duree, type, statut, dateDebut, dateFin, createdAt, updatedAt, formateur, capaciteMax, prerequis);
    }

    @Override
    public String toString() {
        return "Formation{" +
                "id=" + id +
                ", titre='" + titre + '\'' +
                ", description='" + description + '\'' +
                ", niveau='" + niveau + '\'' +
                ", duree='" + duree + '\'' +
                ", type='" + type + '\'' +
                ", statut='" + statut + '\'' +
                ", dateDebut=" + dateDebut +
                ", dateFin=" + dateFin +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", formateur='" + formateur + '\'' +
                ", capaciteMax=" + capaciteMax +
                ", prerequis='" + prerequis + '\'' +
                '}';
    }
}
