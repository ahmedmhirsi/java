package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing votes on decisions.
 * Corresponds to the 'decision_vote' table.
 */
public class DecisionVote {
    private int id;
    private String voterName;
    private String vote;
    private LocalDateTime votedAt;
    private int decisionId;
    private String justification;
    private LocalDateTime updatedAt;

    public DecisionVote() {}

    public DecisionVote(int id, String voterName, String vote, LocalDateTime votedAt,
                        int decisionId, String justification, LocalDateTime updatedAt) {
        this.id = id;
        this.voterName = voterName;
        this.vote = vote;
        this.votedAt = votedAt;
        this.decisionId = decisionId;
        this.justification = justification;
        this.updatedAt = updatedAt;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getVoterName() {
        return voterName;
    }

    public void setVoterName(String voterName) {
        this.voterName = voterName;
    }

    public String getVote() {
        return vote;
    }

    public void setVote(String vote) {
        this.vote = vote;
    }

    public LocalDateTime getVotedAt() {
        return votedAt;
    }

    public void setVotedAt(LocalDateTime votedAt) {
        this.votedAt = votedAt;
    }

    public int getDecisionId() {
        return decisionId;
    }

    public void setDecisionId(int decisionId) {
        this.decisionId = decisionId;
    }

    public String getJustification() {
        return justification;
    }

    public void setJustification(String justification) {
        this.justification = justification;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DecisionVote that = (DecisionVote) o;
        return id == that.id &&
                decisionId == that.decisionId &&
                Objects.equals(voterName, that.voterName) &&
                Objects.equals(vote, that.vote) &&
                Objects.equals(votedAt, that.votedAt) &&
                Objects.equals(justification, that.justification) &&
                Objects.equals(updatedAt, that.updatedAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, voterName, vote, votedAt, decisionId, justification, updatedAt);
    }

    @Override
    public String toString() {
        return "DecisionVote{" +
                "id=" + id +
                ", voterName='" + voterName + '\'' +
                ", vote='" + vote + '\'' +
                ", votedAt=" + votedAt +
                ", decisionId=" + decisionId +
                ", justification='" + justification + '\'' +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
