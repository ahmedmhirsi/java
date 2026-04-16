package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing polls/surveys.
 * Corresponds to the 'poll' table.
 */
public class Poll {
    private int idPoll;
    private String question;
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime expiresAt;
    private String statut;
    private String createdBy;
    private boolean isActive;
    private boolean allowMultipleChoices;
    private boolean isAnonymous;

    public Poll() {}

    public Poll(int idPoll, String question, String description, LocalDateTime createdAt,
               LocalDateTime expiresAt, String statut, String createdBy, boolean isActive,
               boolean allowMultipleChoices, boolean isAnonymous) {
        this.idPoll = idPoll;
        this.question = question;
        this.description = description;
        this.createdAt = createdAt;
        this.expiresAt = expiresAt;
        this.statut = statut;
        this.createdBy = createdBy;
        this.isActive = isActive;
        this.allowMultipleChoices = allowMultipleChoices;
        this.isAnonymous = isAnonymous;
    }

    // Getters and Setters
    public int getIdPoll() {
        return idPoll;
    }

    public void setIdPoll(int idPoll) {
        this.idPoll = idPoll;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(LocalDateTime expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public boolean isAllowMultipleChoices() {
        return allowMultipleChoices;
    }

    public void setAllowMultipleChoices(boolean allowMultipleChoices) {
        this.allowMultipleChoices = allowMultipleChoices;
    }

    public boolean isAnonymous() {
        return isAnonymous;
    }

    public void setAnonymous(boolean anonymous) {
        isAnonymous = anonymous;
    }

    // Utility methods
    public boolean isExpired() {
        return expiresAt != null && LocalDateTime.now().isAfter(expiresAt);
    }

    public boolean isOpen() {
        return isActive && !isExpired();
    }

    public long getDaysUntilExpiration() {
        if (expiresAt == null) return -1;
        return java.time.Duration.between(LocalDateTime.now(), expiresAt).toDays();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Poll poll = (Poll) o;
        return idPoll == poll.idPoll &&
                Objects.equals(question, poll.question) &&
                Objects.equals(description, poll.description) &&
                Objects.equals(createdAt, poll.createdAt) &&
                Objects.equals(expiresAt, poll.expiresAt) &&
                Objects.equals(statut, poll.statut) &&
                Objects.equals(createdBy, poll.createdBy) &&
                isActive == poll.isActive &&
                allowMultipleChoices == poll.allowMultipleChoices &&
                isAnonymous == poll.isAnonymous;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idPoll, question, description, createdAt, expiresAt, statut, createdBy, isActive, allowMultipleChoices, isAnonymous);
    }

    @Override
    public String toString() {
        return "Poll{" +
                "idPoll=" + idPoll +
                ", question='" + question + '\'' +
                ", description='" + description + '\'' +
                ", createdAt=" + createdAt +
                ", expiresAt=" + expiresAt +
                ", statut='" + statut + '\'' +
                ", createdBy='" + createdBy + '\'' +
                ", isActive=" + isActive +
                ", allowMultipleChoices=" + allowMultipleChoices +
                ", isAnonymous=" + isAnonymous +
                '}';
    }
}
