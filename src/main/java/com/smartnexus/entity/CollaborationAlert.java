package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing collaboration alerts and notifications.
 * Corresponds to the 'collaboration_alert' table.
 */
public class CollaborationAlert {
    private int id;
    private String alertType;
    private String severity;
    private String message;
    private boolean isResolved;
    private LocalDateTime createdAt;
    private LocalDateTime resolvedAt;
    private int channelId;
    private String resolvedBy;

    public CollaborationAlert() {}

    public CollaborationAlert(int id, String alertType, String severity, String message,
                             boolean isResolved, LocalDateTime createdAt, 
                             LocalDateTime resolvedAt, int channelId, String resolvedBy) {
        this.id = id;
        this.alertType = alertType;
        this.severity = severity;
        this.message = message;
        this.isResolved = isResolved;
        this.createdAt = createdAt;
        this.resolvedAt = resolvedAt;
        this.channelId = channelId;
        this.resolvedBy = resolvedBy;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAlertType() {
        return alertType;
    }

    public void setAlertType(String alertType) {
        this.alertType = alertType;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isResolved() {
        return isResolved;
    }

    public void setResolved(boolean resolved) {
        isResolved = resolved;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getResolvedAt() {
        return resolvedAt;
    }

    public void setResolvedAt(LocalDateTime resolvedAt) {
        this.resolvedAt = resolvedAt;
    }

    public int getChannelId() {
        return channelId;
    }

    public void setChannelId(int channelId) {
        this.channelId = channelId;
    }

    public String getResolvedBy() {
        return resolvedBy;
    }

    public void setResolvedBy(String resolvedBy) {
        this.resolvedBy = resolvedBy;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CollaborationAlert that = (CollaborationAlert) o;
        return id == that.id &&
                isResolved == that.isResolved &&
                channelId == that.channelId &&
                Objects.equals(alertType, that.alertType) &&
                Objects.equals(severity, that.severity) &&
                Objects.equals(message, that.message) &&
                Objects.equals(createdAt, that.createdAt) &&
                Objects.equals(resolvedAt, that.resolvedAt) &&
                Objects.equals(resolvedBy, that.resolvedBy);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, alertType, severity, message, isResolved, createdAt, resolvedAt, channelId, resolvedBy);
    }

    @Override
    public String toString() {
        return "CollaborationAlert{" +
                "id=" + id +
                ", alertType='" + alertType + '\'' +
                ", severity='" + severity + '\'' +
                ", message='" + message + '\'' +
                ", isResolved=" + isResolved +
                ", createdAt=" + createdAt +
                ", resolvedAt=" + resolvedAt +
                ", channelId=" + channelId +
                ", resolvedBy='" + resolvedBy + '\'' +
                '}';
    }
}
