package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing responses (likely to inquiries or feedback).
 * Corresponds to the 'reponse' table.
 */
public class Reponse {
    private int id;
    private String message;
    private LocalDateTime dateReponse;
    private String auteur;
    private String statut;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Integer messageId;
    private String sujet;
    private String destinataire;

    public Reponse() {}

    public Reponse(int id, String message, LocalDateTime dateReponse, String auteur, String statut,
                   LocalDateTime createdAt, LocalDateTime updatedAt, Integer messageId,
                   String sujet, String destinataire) {
        this.id = id;
        this.message = message;
        this.dateReponse = dateReponse;
        this.auteur = auteur;
        this.statut = statut;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.messageId = messageId;
        this.sujet = sujet;
        this.destinataire = destinataire;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getDateReponse() {
        return dateReponse;
    }

    public void setDateReponse(LocalDateTime dateReponse) {
        this.dateReponse = dateReponse;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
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

    public Integer getMessageId() {
        return messageId;
    }

    public void setMessageId(Integer messageId) {
        this.messageId = messageId;
    }

    public String getSujet() {
        return sujet;
    }

    public void setSujet(String sujet) {
        this.sujet = sujet;
    }

    public String getDestinataire() {
        return destinataire;
    }

    public void setDestinataire(String destinataire) {
        this.destinataire = destinataire;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Reponse reponse = (Reponse) o;
        return id == reponse.id &&
                Objects.equals(message, reponse.message) &&
                Objects.equals(dateReponse, reponse.dateReponse) &&
                Objects.equals(auteur, reponse.auteur) &&
                Objects.equals(statut, reponse.statut) &&
                Objects.equals(createdAt, reponse.createdAt) &&
                Objects.equals(updatedAt, reponse.updatedAt) &&
                Objects.equals(messageId, reponse.messageId) &&
                Objects.equals(sujet, reponse.sujet) &&
                Objects.equals(destinataire, reponse.destinataire);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, message, dateReponse, auteur, statut, createdAt, updatedAt, messageId, sujet, destinataire);
    }

    @Override
    public String toString() {
        return "Reponse{" +
                "id=" + id +
                ", message='" + message + '\'' +
                ", dateReponse=" + dateReponse +
                ", auteur='" + auteur + '\'' +
                ", statut='" + statut + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", messageId=" + messageId +
                ", sujet='" + sujet + '\'' +
                ", destinataire='" + destinataire + '\'' +
                '}';
    }
}
