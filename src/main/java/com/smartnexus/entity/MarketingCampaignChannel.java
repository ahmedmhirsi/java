package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing marketing campaign channels.
 * Corresponds to the 'marketing_campaign_channel' table.
 */
public class MarketingCampaignChannel {
    private int id;
    private int expectedLeads;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private int campaignId;
    private int channelId;
    private Integer actualLeads;
    private Double conversionRate;

    public MarketingCampaignChannel() {}

    public MarketingCampaignChannel(int id, int expectedLeads, String status,
                                   LocalDateTime createdAt, LocalDateTime updatedAt,
                                   int campaignId, int channelId, Integer actualLeads,
                                   Double conversionRate) {
        this.id = id;
        this.expectedLeads = expectedLeads;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.campaignId = campaignId;
        this.channelId = channelId;
        this.actualLeads = actualLeads;
        this.conversionRate = conversionRate;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getExpectedLeads() {
        return expectedLeads;
    }

    public void setExpectedLeads(int expectedLeads) {
        this.expectedLeads = expectedLeads;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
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

    public int getChannelId() {
        return channelId;
    }

    public void setChannelId(int channelId) {
        this.channelId = channelId;
    }

    public Integer getActualLeads() {
        return actualLeads;
    }

    public void setActualLeads(Integer actualLeads) {
        this.actualLeads = actualLeads;
    }

    public Double getConversionRate() {
        return conversionRate;
    }

    public void setConversionRate(Double conversionRate) {
        this.conversionRate = conversionRate;
    }

    // Utility methods
    public Double getLeadAchievementRate() {
        if (expectedLeads == 0) return null;
        if (actualLeads == null) return 0.0;
        return (double) actualLeads / expectedLeads * 100;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MarketingCampaignChannel that = (MarketingCampaignChannel) o;
        return id == that.id &&
                expectedLeads == that.expectedLeads &&
                campaignId == that.campaignId &&
                channelId == that.channelId &&
                Objects.equals(status, that.status) &&
                Objects.equals(createdAt, that.createdAt) &&
                Objects.equals(updatedAt, that.updatedAt) &&
                Objects.equals(actualLeads, that.actualLeads) &&
                Objects.equals(conversionRate, that.conversionRate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, expectedLeads, status, createdAt, updatedAt, campaignId, channelId, actualLeads, conversionRate);
    }

    @Override
    public String toString() {
        return "MarketingCampaignChannel{" +
                "id=" + id +
                ", expectedLeads=" + expectedLeads +
                ", status='" + status + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", campaignId=" + campaignId +
                ", channelId=" + channelId +
                ", actualLeads=" + actualLeads +
                ", conversionRate=" + conversionRate +
                '}';
    }
}
