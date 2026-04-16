package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing marketing messages.
 * Corresponds to the 'marketing_message' table.
 */
public class MarketingMessage {
    private int id;
    private String variant;
    private String content;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private int campaignId;
    private String subject;
    private String messageType;
    private boolean isActive;

    public MarketingMessage() {}

    public MarketingMessage(int id, String variant, String content, LocalDateTime createdAt,
                           LocalDateTime updatedAt, int campaignId, String subject,
                           String messageType, boolean isActive) {
        this.id = id;
        this.variant = variant;
        this.content = content;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.campaignId = campaignId;
        this.subject = subject;
        this.messageType = messageType;
        this.isActive = isActive;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getVariant() {
        return variant;
    }

    public void setVariant(String variant) {
        this.variant = variant;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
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

    public int getCampaignId() {
        return campaignId;
    }

    public void setCampaignId(int campaignId) {
        this.campaignId = campaignId;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getMessageType() {
        return messageType;
    }

    public void setMessageType(String messageType) {
        this.messageType = messageType;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MarketingMessage that = (MarketingMessage) o;
        return id == that.id &&
                campaignId == that.campaignId &&
                isActive == that.isActive &&
                Objects.equals(variant, that.variant) &&
                Objects.equals(content, that.content) &&
                Objects.equals(createdAt, that.createdAt) &&
                Objects.equals(updatedAt, that.updatedAt) &&
                Objects.equals(subject, that.subject) &&
                Objects.equals(messageType, that.messageType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, variant, content, createdAt, updatedAt, campaignId, subject, messageType, isActive);
    }

    @Override
    public String toString() {
        return "MarketingMessage{" +
                "id=" + id +
                ", variant='" + variant + '\'' +
                ", content='" + content + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", campaignId=" + campaignId +
                ", subject='" + subject + '\'' +
                ", messageType='" + messageType + '\'' +
                ", isActive=" + isActive +
                '}';
    }
}
