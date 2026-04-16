package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing team decisions.
 * Corresponds to the 'decision' table.
 */
public class Decision {
    private int id;
    private String titre;
    private String contexte;
    private String description;
    private String statut;
    private LocalDateTime createdAt;
    private LocalDateTime decidedAt;
    private String decisionMaker;
    private Integer channelId;
    private String impact;

    public Decision() {}

    public Decision(int id, String titre, String contexte, String description, String statut,
                   LocalDateTime createdAt, LocalDateTime decidedAt, String decisionMaker,
                   Integer channelId, String impact) {
        this.id = id;
        this.titre = titre;
        this.contexte = contexte;
        this.description = description;
        this.statut = statut;
        this.createdAt = createdAt;
        this.decidedAt = decidedAt;
        this.decisionMaker = decisionMaker;
        this.channelId = channelId;
        this.impact = impact;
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

    public String getContexte() {
        return contexte;
    }

    public void setContexte(String contexte) {
        this.contexte = contexte;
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

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getDecidedAt() {
        return decidedAt;
    }

    public void setDecidedAt(LocalDateTime decidedAt) {
        this.decidedAt = decidedAt;
    }

    public String getDecisionMaker() {
        return decisionMaker;
    }

    public void setDecisionMaker(String decisionMaker) {
        this.decisionMaker = decisionMaker;
    }

    public Integer getChannelId() {
        return channelId;
    }

    public void setChannelId(Integer channelId) {
        this.channelId = channelId;
    }

    public String getImpact() {
        return impact;
    }

    public void setImpact(String impact) {
        this.impact = impact;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Decision decision = (Decision) o;
        return id == decision.id &&
                Objects.equals(titre, decision.titre) &&
                Objects.equals(contexte, decision.contexte) &&
                Objects.equals(description, decision.description) &&
                Objects.equals(statut, decision.statut) &&
                Objects.equals(createdAt, decision.createdAt) &&
                Objects.equals(decidedAt, decision.decidedAt) &&
                Objects.equals(decisionMaker, decision.decisionMaker) &&
                Objects.equals(channelId, decision.channelId) &&
                Objects.equals(impact, decision.impact);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, titre, contexte, description, statut, createdAt, decidedAt, decisionMaker, channelId, impact);
    }

    @Override
    public String toString() {
        return "Decision{" +
                "id=" + id +
                ", titre='" + titre + '\'' +
                ", contexte='" + contexte + '\'' +
                ", description='" + description + '\'' +
                ", statut='" + statut + '\'' +
                ", createdAt=" + createdAt +
                ", decidedAt=" + decidedAt +
                ", decisionMaker='" + decisionMaker + '\'' +
                ", channelId=" + channelId +
                ", impact='" + impact + '\'' +
                '}';
    }
}
