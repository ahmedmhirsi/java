package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing projects.
 * Corresponds to the 'projet' table.
 */
public class Projet {
    private int id;
    private String titre;
    private String description;
    private String statut;
    private LocalDateTime dateDebut;
    private LocalDateTime dateFinPrevue;
    private LocalDateTime dateFinReelle;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String chefProjet;
    private String client;
    private Double budget;
    private String priorite;

    public Projet() {}

    public Projet(int id, String titre, String description, String statut,
                 LocalDateTime dateDebut, LocalDateTime dateFinPrevue, LocalDateTime dateFinReelle,
                 LocalDateTime createdAt, LocalDateTime updatedAt, String chefProjet,
                 String client, Double budget, String priorite) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.statut = statut;
        this.dateDebut = dateDebut;
        this.dateFinPrevue = dateFinPrevue;
        this.dateFinReelle = dateFinReelle;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.chefProjet = chefProjet;
        this.client = client;
        this.budget = budget;
        this.priorite = priorite;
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

    public LocalDateTime getDateFinPrevue() {
        return dateFinPrevue;
    }

    public void setDateFinPrevue(LocalDateTime dateFinPrevue) {
        this.dateFinPrevue = dateFinPrevue;
    }

    public LocalDateTime getDateFinReelle() {
        return dateFinReelle;
    }

    public void setDateFinReelle(LocalDateTime dateFinReelle) {
        this.dateFinReelle = dateFinReelle;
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

    public String getChefProjet() {
        return chefProjet;
    }

    public void setChefProjet(String chefProjet) {
        this.chefProjet = chefProjet;
    }

    public String getClient() {
        return client;
    }

    public void setClient(String client) {
        this.client = client;
    }

    public Double getBudget() {
        return budget;
    }

    public void setBudget(Double budget) {
        this.budget = budget;
    }

    public String getPriorite() {
        return priorite;
    }

    public void setPriorite(String priorite) {
        this.priorite = priorite;
    }

    // Utility methods
    public boolean isCompleted() {
        return "Terminé".equals(statut);
    }

    public boolean isDelayed() {
        return dateFinReelle != null && dateFinPrevue != null && dateFinReelle.isAfter(dateFinPrevue);
    }

    public long getDurationInDays() {
        if (dateDebut == null) return 0;
        LocalDateTime end = dateFinReelle != null ? dateFinReelle : dateFinPrevue;
        return end != null ? java.time.Duration.between(dateDebut, end).toDays() : 0;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Projet projet = (Projet) o;
        return id == projet.id &&
                Objects.equals(titre, projet.titre) &&
                Objects.equals(description, projet.description) &&
                Objects.equals(statut, projet.statut) &&
                Objects.equals(dateDebut, projet.dateDebut) &&
                Objects.equals(dateFinPrevue, projet.dateFinPrevue) &&
                Objects.equals(dateFinReelle, projet.dateFinReelle) &&
                Objects.equals(createdAt, projet.createdAt) &&
                Objects.equals(updatedAt, projet.updatedAt) &&
                Objects.equals(chefProjet, projet.chefProjet) &&
                Objects.equals(client, projet.client) &&
                Objects.equals(budget, projet.budget) &&
                Objects.equals(priorite, projet.priorite);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, titre, description, statut, dateDebut, dateFinPrevue, dateFinReelle, createdAt, updatedAt, chefProjet, client, budget, priorite);
    }

    @Override
    public String toString() {
        return "Projet{" +
                "id=" + id +
                ", titre='" + titre + '\'' +
                ", description='" + description + '\'' +
                ", statut='" + statut + '\'' +
                ", dateDebut=" + dateDebut +
                ", dateFinPrevue=" + dateFinPrevue +
                ", dateFinReelle=" + dateFinReelle +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", chefProjet='" + chefProjet + '\'' +
                ", client='" + client + '\'' +
                ", budget=" + budget +
                ", priorite='" + priorite + '\'' +
                '}';
    }
}
