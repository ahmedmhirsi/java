package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing sprints in agile development.
 * Corresponds to the 'sprint' table.
 */
public class Sprint {
    private int id;
    private String nom;
    private java.time.LocalDate dateDebut;
    private java.time.LocalDate dateFin;
    private String statut;
    private String objectif;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Integer projetId;
    private String description;
    private Integer storyPoints;

    public Sprint() {}

    public Sprint(int id, String nom, java.time.LocalDate dateDebut, java.time.LocalDate dateFin,
                 String statut, String objectif, LocalDateTime createdAt, LocalDateTime updatedAt,
                 Integer projetId, String description, Integer storyPoints) {
        this.id = id;
        this.nom = nom;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.statut = statut;
        this.objectif = objectif;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.projetId = projetId;
        this.description = description;
        this.storyPoints = storyPoints;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public java.time.LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(java.time.LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public java.time.LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(java.time.LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = stat;
    }

    public String getObjectif() {
        return objectif;
    }

    public void setObjectif(String objectif) {
        this.objectif = objectif;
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

    public Integer getProjetId() {
        return projetId;
    }

    public void setProjetId(Integer projetId) {
        this.projetId = projetId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getStoryPoints() {
        return storyPoints;
    }

    public void setStoryPoints(Integer storyPoints) {
        this.storyPoints = storyPoints;
    }

    // Utility methods
    public boolean isActive() {
        return "Actif".equals(statut);
    }

    public boolean isCompleted() {
        return "Terminé".equals(statut);
    }

    public long getDurationInDays() {
        if (dateDebut == null || dateFin == null) return 0;
        return java.time.Duration.between(dateDebut.atStartOfDay(), dateFin.atStartOfDay()).toDays() + 1;
    }

    public boolean isDelayed() {
        java.time.LocalDate today = java.time.LocalDate.now();
        return dateFin != null && today.isAfter(dateFin) && !isCompleted();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Sprint sprint = (Sprint) o;
        return id == sprint.id &&
                Objects.equals(nom, sprint.nom) &&
                Objects.equals(dateDebut, sprint.dateDebut) &&
                Objects.equals(dateFin, sprint.dateFin) &&
                Objects.equals(statut, sprint.statut) &&
                Objects.equals(objectif, sprint.objectif) &&
                Objects.equals(createdAt, sprint.createdAt) &&
                Objects.equals(updatedAt, sprint.updatedAt) &&
                Objects.equals(projetId, sprint.projetId) &&
                Objects.equals(description, sprint.description) &&
                Objects.equals(storyPoints, sprint.storyPoints);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nom, dateDebut, dateFin, statut, objectif, createdAt, updatedAt, projetId, description, storyPoints);
    }

    @Override
    public String toString() {
        return "Sprint{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", dateDebut=" + dateDebut +
                ", dateFin=" + dateFin +
                ", statut='" + statut + '\'' +
                ", objectif='" + objectif + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", projetId=" + projetId +
                ", description='" + description + '\'' +
                ", storyPoints=" + storyPoints +
                '}';
    }
}
