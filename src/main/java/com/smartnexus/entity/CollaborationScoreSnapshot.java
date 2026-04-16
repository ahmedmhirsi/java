package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing collaboration score snapshots over time.
 * Corresponds to the 'collaboration_score_snapshot' table.
 */
public class CollaborationScoreSnapshot {
    private int id;
    private String periodWeek;
    private double globalScore;
    private int activeMembers;
    private int totalMessages;
    private int totalMeetings;
    private LocalDateTime createdAt;
    private String metricsBreakdown;

    public CollaborationScoreSnapshot() {}

    public CollaborationScoreSnapshot(int id, String periodWeek, double globalScore,
                                     int activeMembers, int totalMessages, int totalMeetings,
                                     LocalDateTime createdAt, String metricsBreakdown) {
        this.id = id;
        this.periodWeek = periodWeek;
        this.globalScore = globalScore;
        this.activeMembers = activeMembers;
        this.totalMessages = totalMessages;
        this.totalMeetings = totalMeetings;
        this.createdAt = createdAt;
        this.metricsBreakdown = metricsBreakdown;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPeriodWeek() {
        return periodWeek;
    }

    public void setPeriodWeek(String periodWeek) {
        this.periodWeek = periodWeek;
    }

    public double getGlobalScore() {
        return globalScore;
    }

    public void setGlobalScore(double globalScore) {
        this.globalScore = globalScore;
    }

    public int getActiveMembers() {
        return activeMembers;
    }

    public void setActiveMembers(int activeMembers) {
        this.activeMembers = activeMembers;
    }

    public int getTotalMessages() {
        return totalMessages;
    }

    public void setTotalMessages(int totalMessages) {
        this.totalMessages = totalMessages;
    }

    public int getTotalMeetings() {
        return totalMeetings;
    }

    public void setTotalMeetings(int totalMeetings) {
        this.totalMeetings = totalMeetings;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getMetricsBreakdown() {
        return metricsBreakdown;
    }

    public void setMetricsBreakdown(String metricsBreakdown) {
        this.metricsBreakdown = metricsBreakdown;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CollaborationScoreSnapshot that = (CollaborationScoreSnapshot) o;
        return id == that.id &&
                Double.compare(that.globalScore, globalScore) == 0 &&
                activeMembers == that.activeMembers &&
                totalMessages == that.totalMessages &&
                totalMeetings == that.totalMeetings &&
                Objects.equals(periodWeek, that.periodWeek) &&
                Objects.equals(createdAt, that.createdAt) &&
                Objects.equals(metricsBreakdown, that.metricsBreakdown);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, periodWeek, globalScore, activeMembers, totalMessages, totalMeetings, createdAt, metricsBreakdown);
    }

    @Override
    public String toString() {
        return "CollaborationScoreSnapshot{" +
                "id=" + id +
                ", periodWeek='" + periodWeek + '\'' +
                ", globalScore=" + globalScore +
                ", activeMembers=" + activeMembers +
                ", totalMessages=" + totalMessages +
                ", totalMeetings=" + totalMeetings +
                ", createdAt=" + createdAt +
                ", metricsBreakdown='" + metricsBreakdown + '\'' +
                '}';
    }
}
