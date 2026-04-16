package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing project milestones.
 * Corresponds to the 'jalon' table.
 */
public class Jalon {
    private int id;
    private String titre;
    private String description;
    private java.time.LocalDate datePrevue;
    private java.time.LocalDate dateEffective;
    private String statut;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Integer projetId;
    private String priorite;
    private String responsable;

    public Jalon() {}

    public Jalon(int id, String titre, String description, java.time.LocalDate datePrevue,
                 java.time.LocalDate dateEffective, String statut, LocalDateTime createdAt,
                 LocalDateTime updatedAt, Integer projetId, String priorite, String responsable) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.datePrevue = datePrevue;
        this.dateEffective = dateEffective;
        this.statut = statut;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.projetId = projetId;
        this.priorite = priorite;
        this.responsable = responsable;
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

    public java.time.LocalDate getDatePrevue() {
        return datePrevue;
    }

    public void setDatePrevue(java.time.LocalDate datePrevue) {
        this.datePrevue = datePrevue;
    }

    public java.time.LocalDate getDateEffective() {
        return dateEffective;
    }

    public void setDateEffective(java.time.LocalDate dateEffective) {
        this.dateEffective = dateEffective;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = stat;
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

    public String getPriorite() {
        return priorite;
    }

    public void setPriorite(String priorite) {
        this.priorite = priorite;
    }

    public String getResponsable() {
        return responsable;
    }

    public void setResponsable(String responsable) {
        this.responsable = responsable;
    }

    // Utility methods
    public boolean isCompleted() {
        return "Terminé".equals(statut) || "Atteint".equals(statut);
    }

    public boolean isDelayed() {
        if (datePrevue == null || isCompleted()) return false;
        java.time.LocalDate today = java.time.LocalDate.now();
        return today.isAfter(datePrevue);
    }

    public long getDelayInDays() {
        if (!isDelayed()) return 0;
        return java.time.Duration.between(datePrevue.atStartOfDay(), java.time.LocalDate.now().atStartOfDay()).toDays();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Jalon jalon = (Jalon) o;
        return id == jalon.id &&
                Objects.equals(titre, jalon.titre) &&
                Objects.equals(description, jalon.description) &&
                Objects.equals(datePrevue, jalon.datePrevue) &&
                Objects.equals(dateEffective, jalon.dateEffective) &&
                Objects.equals(statut, jalon.statut) &&
                Objects.equals(createdAt, jalon.createdAt) &&
                Objects.equals(updatedAt, jalon.updatedAt) &&
                Objects.equals(projetId, jalon.projetId) &&
                Objects.equals(priorite, jalon.priorite) &&
                Objects.equals(responsable, jalon.responsable);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, titre, description, datePrevue, dateEffective, statut, createdAt, updatedAt, projetId, priorite, responsable);
    }

    @Override
    public String toString() {
        return "Jalon{" +
                "id=" + id +
                ", titre='" + titre + '\'' +
                ", description='" + description + '\'' +
                ", datePrevue=" + datePrevue +
                ", dateEffective=" + dateEffective +
                ", statut='" + statut + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", projetId=" + projetId +
                ", priorite='" + priorite + '\'' +
                ", responsable='" + responsable + '\'' +
                '}';
    }
}
