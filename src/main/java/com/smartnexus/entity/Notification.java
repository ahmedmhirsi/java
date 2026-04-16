package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing system notifications.
 * Corresponds to the 'notification' table.
 */
public class Notification {
    private int id;
    private String type;
    private LocalDateTime createdAt;
    private String titre;
    private String message;
    private String statut;
    private LocalDateTime luLe;
    private String destinataire;
    private Integer priorite;
    private LocalDateTime expireLe;

    public Notification() {}

    public Notification(int id, String type, LocalDateTime createdAt, String titre, String message,
                       String statut, LocalDateTime luLe, String destinataire, Integer priorite,
                       LocalDateTime expireLe) {
        this.id = id;
        this.type = type;
        this.createdAt = createdAt;
        this.titre = titre;
        this.message = message;
        this.statut = statut;
        this.luLe = luLe;
        this.destinataire = destinataire;
        this.priorite = priorite;
        this.expireLe = expireLe;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public LocalDateTime getLuLe() {
        return luLe;
    }

    public void setLuLe(LocalDateTime luLe) {
        this.luLe = luLe;
    }

    public String getDestinataire() {
        return destinataire;
    }

    public void setDestinataire(String destinataire) {
        this.destinataire = destinataire;
    }

    public Integer getPriorite() {
        return priorite;
    }

    public void setPriorite(Integer priorite) {
        this.priorite = priorite;
    }

    public LocalDateTime getExpireLe() {
        return expireLe;
    }

    public void setExpireLe(LocalDateTime expireLe) {
        this.expireLe = expireLe;
    }

    // Utility methods
    public boolean isLu() {
        return luLe != null;
    }

    public boolean isExpired() {
        return expireLe != null && LocalDateTime.now().isAfter(expireLe);
    }

    public boolean isUrgent() {
        return priorite != null && priorite <= 2;
    }

    public void marquerCommeLu() {
        this.luLe = LocalDateTime.now();
        this.statut = "Lu";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Notification that = (Notification) o;
        return id == that.id &&
                Objects.equals(type, that.type) &&
                Objects.equals(createdAt, that.createdAt) &&
                Objects.equals(titre, that.titre) &&
                Objects.equals(message, that.message) &&
                Objects.equals(statut, that.statut) &&
                Objects.equals(luLe, that.luLe) &&
                Objects.equals(destinataire, that.destinataire) &&
                Objects.equals(priorite, that.priorite) &&
                Objects.equals(expireLe, that.expireLe);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, type, createdAt, titre, message, statut, luLe, destinataire, priorite, expireLe);
    }

    @Override
    public String toString() {
        return "Notification{" +
                "id=" + id +
                ", type='" + type + '\'' +
                ", createdAt=" + createdAt +
                ", titre='" + titre + '\'' +
                ", message='" + message + '\'' +
                ", statut='" + statut + '\'' +
                ", luLe=" + luLe +
                ", destinataire='" + destinataire + '\'' +
                ", priorite=" + priorite +
                ", expireLe=" + expireLe +
                '}';
    }
}
