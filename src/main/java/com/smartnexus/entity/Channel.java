package com.smartnexus.entity;

import java.util.Objects;

/**
 * Entity representing a channel in the SmartNexus system.
 * Corresponds to the 'channel' table in the database.
 */
public class Channel {
    private int idChannel;
    private String nom;
    private String type;
    private String description;
    private String statut;
    private Integer maxParticipants;
    private boolean isLocked;

    public Channel() {}

    public Channel(int idChannel, String nom, String type, String description, 
                   String statut, Integer maxParticipants, boolean isLocked) {
        this.idChannel = idChannel;
        this.nom = nom;
        this.type = type;
        this.description = description;
        this.statut = statut;
        this.maxParticipants = maxParticipants;
        this.isLocked = isLocked;
    }

    // Getters and Setters
    public int getIdChannel() {
        return idChannel;
    }

    public void setIdChannel(int idChannel) {
        this.idChannel = idChannel;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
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

    public Integer getMaxParticipants() {
        return maxParticipants;
    }

    public void setMaxParticipants(Integer maxParticipants) {
        this.maxParticipants = maxParticipants;
    }

    public boolean isLocked() {
        return isLocked;
    }

    public void setLocked(boolean locked) {
        isLocked = locked;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Channel channel = (Channel) o;
        return idChannel == channel.idChannel &&
                isLocked == channel.isLocked &&
                Objects.equals(nom, channel.nom) &&
                Objects.equals(type, channel.type) &&
                Objects.equals(description, channel.description) &&
                Objects.equals(statut, channel.statut) &&
                Objects.equals(maxParticipants, channel.maxParticipants);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idChannel, nom, type, description, statut, maxParticipants, isLocked);
    }

    @Override
    public String toString() {
        return "Channel{" +
                "idChannel=" + idChannel +
                ", nom='" + nom + '\'' +
                ", type='" + type + '\'' +
                ", description='" + description + '\'' +
                ", statut='" + statut + '\'' +
                ", maxParticipants=" + maxParticipants +
                ", isLocked=" + isLocked +
                '}';
    }
}
