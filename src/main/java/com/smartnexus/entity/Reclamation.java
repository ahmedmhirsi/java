package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing customer complaints/claims.
 * Corresponds to the 'reclamation' table.
 */
public class Reclamation {
    private int id;
    private String titre;
    private String description;
    private String statut;
    private String priorite;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String client;
    private String email;
    private String telephone;
    private LocalDateTime dateResolution;
    private String resolution;
    private Integer assigneA;

    public Reclamation() {}

    public Reclamation(int id, String titre, String description, String statut, String priorite,
                       LocalDateTime createdAt, LocalDateTime updatedAt, String client,
                       String email, String telephone, LocalDateTime dateResolution,
                       String resolution, Integer assigneA) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.statut = statut;
        this.priorite = priorite;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.client = client;
        this.email = email;
        this.telephone = telephone;
        this.dateResolution = dateResolution;
        this.resolution = resolution;
        this.assigneA = assigneA;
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

    public String getPriorite() {
        return priorite;
    }

    public void setPriorite(String priorite) {
        this.priorite = priorite;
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

    public String getClient() {
        return client;
    }

    public void setClient(String client) {
        this.client = client;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public LocalDateTime getDateResolution() {
        return dateResolution;
    }

    public void setDateResolution(LocalDateTime dateResolution) {
        this.dateResolution = dateResolution;
    }

    public String getResolution() {
        return resolution;
    }

    public void setResolution(String resolution) {
        this.resolution = resolution;
    }

    public Integer getAssigneA() {
        return assigneA;
    }

    public void setAssigneA(Integer assigneA) {
        this.assigneA = assigneA;
    }

    // Utility methods
    public boolean isOuvert() {
        return "Ouvert".equals(statut) || "Open".equals(statut);
    }

    public boolean isEnCours() {
        return "En cours".equals(statut) || "In Progress".equals(statut);
    }

    public boolean isResolu() {
        return "Résolu".equals(statut) || "Resolved".equals(statut);
    }

    public boolean isFerme() {
        return "Fermé".equals(statut) || "Closed".equals(statut);
    }

    public boolean isUrgent() {
        return "Urgent".equals(priorite) || "High".equals(priorite);
    }

    public boolean isAssigne() {
        return assigneA != null;
    }

    public long getTempsResolutionEnJours() {
        if (dateResolution == null || createdAt == null) return -1;
        return java.time.Duration.between(createdAt, dateResolution).toDays();
    }

    public void marquerCommeResolu(String resolution) {
        this.dateResolution = LocalDateTime.now();
        this.resolution = resolution;
        this.statut = "Résolu";
        this.updatedAt = LocalDateTime.now();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Reclamation that = (Reclamation) o;
        return id == that.id &&
                Objects.equals(titre, that.titre) &&
                Objects.equals(description, that.description) &&
                Objects.equals(statut, that.statut) &&
                Objects.equals(priorite, that.priorite) &&
                Objects.equals(createdAt, that.createdAt) &&
                Objects.equals(updatedAt, that.updatedAt) &&
                Objects.equals(client, that.client) &&
                Objects.equals(email, that.email) &&
                Objects.equals(telephone, that.telephone) &&
                Objects.equals(dateResolution, that.dateResolution) &&
                Objects.equals(resolution, that.resolution) &&
                Objects.equals(assigneA, that.assigneA);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, titre, description, statut, priorite, createdAt, updatedAt, client, email, telephone, dateResolution, resolution, assigneA);
    }

    @Override
    public String toString() {
        return "Reclamation{" +
                "id=" + id +
                ", titre='" + titre + '\'' +
                ", description='" + description + '\'' +
                ", statut='" + statut + '\'' +
                ", priorite='" + priorite + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", client='" + client + '\'' +
                ", email='" + email + '\'' +
                ", telephone='" + telephone + '\'' +
                ", dateResolution=" + dateResolution +
                ", resolution='" + resolution + '\'' +
                ", assigneA=" + assigneA +
                '}';
    }
}
