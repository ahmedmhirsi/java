package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing marketing channels.
 * Corresponds to the 'marketing_channel' table.
 */
public class MarketingChannel {
    private int id;
    private String name;
    private String type;
    private String description;
    private boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String contactInfo;
    private Double costPerLead;

    public MarketingChannel() {}

    public MarketingChannel(int id, String name, String type, String description,
                           boolean isActive, LocalDateTime createdAt, LocalDateTime updatedAt,
                           String contactInfo, Double costPerLead) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.description = description;
        this.isActive = isActive;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.contactInfo = contactInfo;
        this.costPerLead = costPerLead;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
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

    public String getContactInfo() {
        return contactInfo;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }

    public Double getCostPerLead() {
        return costPerLead;
    }

    public void setCostPerLead(Double costPerLead) {
        this.costPerLead = costPerLead;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MarketingChannel that = (MarketingChannel) o;
        return id == that.id &&
                isActive == that.isActive &&
                Objects.equals(name, that.name) &&
                Objects.equals(type, that.type) &&
                Objects.equals(description, that.description) &&
                Objects.equals(createdAt, that.createdAt) &&
                Objects.equals(updatedAt, that.updatedAt) &&
                Objects.equals(contactInfo, that.contactInfo) &&
                Objects.equals(costPerLead, that.costPerLead);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, type, description, isActive, createdAt, updatedAt, contactInfo, costPerLead);
    }

    @Override
    public String toString() {
        return "MarketingChannel{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", description='" + description + '\'' +
                ", isActive=" + isActive +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", contactInfo='" + contactInfo + '\'' +
                ", costPerLead=" + costPerLead +
                '}';
    }
}
