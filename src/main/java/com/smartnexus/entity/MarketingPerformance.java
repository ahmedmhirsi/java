package com.smartnexus.entity;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing marketing performance metrics.
 * Corresponds to the 'marketing_performance' table.
 */
public class MarketingPerformance {
    private int id;
    private BigDecimal totalSpent;
    private int totalLeads;
    private int totalConversions;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String period;
    private int campaignId;
    private Double conversionRate;
    private BigDecimal costPerLead;
    private BigDecimal costPerConversion;

    public MarketingPerformance() {}

    public MarketingPerformance(int id, BigDecimal totalSpent, int totalLeads, int totalConversions,
                               LocalDateTime createdAt, LocalDateTime updatedAt, String period,
                               int campaignId, Double conversionRate, BigDecimal costPerLead,
                               BigDecimal costPerConversion) {
        this.id = id;
        this.totalSpent = totalSpent;
        this.totalLeads = totalLeads;
        this.totalConversions = totalConversions;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.period = period;
        this.campaignId = campaignId;
        this.conversionRate = conversionRate;
        this.costPerLead = costPerLead;
        this.costPerConversion = costPerConversion;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public BigDecimal getTotalSpent() {
        return totalSpent;
    }

    public void setTotalSpent(BigDecimal totalSpent) {
        this.totalSpent = totalSpent;
    }

    public int getTotalLeads() {
        return totalLeads;
    }

    public void setTotalLeads(int totalLeads) {
        this.totalLeads = totalLeads;
    }

    public int getTotalConversions() {
        return totalConversions;
    }

    public void setTotalConversions(int totalConversions) {
        this.totalConversions = totalConversions;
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

    public String getPeriod() {
        return period;
    }

    public void setPeriod(String period) {
        this.period = period;
    }

    public int getCampaignId() {
        return campaignId;
    }

    public void setCampaignId(int campaignId) {
        this.campaignId = campaignId;
    }

    public Double getConversionRate() {
        return conversionRate;
    }

    public void setConversionRate(Double conversionRate) {
        this.conversionRate = conversionRate;
    }

    public BigDecimal getCostPerLead() {
        return costPerLead;
    }

    public void setCostPerLead(BigDecimal costPerLead) {
        this.costPerLead = costPerLead;
    }

    public BigDecimal getCostPerConversion() {
        return costPerConversion;
    }

    public void setCostPerConversion(BigDecimal costPerConversion) {
        this.costPerConversion = costPerConversion;
    }

    // Utility methods
    public Double calculateConversionRate() {
        if (totalLeads == 0) return 0.0;
        return (double) totalConversions / totalLeads * 100;
    }

    public BigDecimal calculateCostPerLead() {
        if (totalLeads == 0) return BigDecimal.ZERO;
        return totalSpent.divide(new BigDecimal(totalLeads), 2, RoundingMode.HALF_UP);
    }

    public BigDecimal calculateCostPerConversion() {
        if (totalConversions == 0) return BigDecimal.ZERO;
        return totalSpent.divide(new BigDecimal(totalConversions), 2, RoundingMode.HALF_UP);
    }

    public BigDecimal calculateROI(BigDecimal revenueFromConversions) {
        if (totalSpent.compareTo(BigDecimal.ZERO) == 0) return BigDecimal.ZERO;
        return revenueFromConversions.subtract(totalSpent)
                                   .divide(totalSpent, 4, RoundingMode.HALF_UP)
                                   .multiply(new BigDecimal("100"));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MarketingPerformance that = (MarketingPerformance) o;
        return id == that.id &&
                totalLeads == that.totalLeads &&
                totalConversions == that.totalConversions &&
                campaignId == that.campaignId &&
                Objects.equals(totalSpent, that.totalSpent) &&
                Objects.equals(createdAt, that.createdAt) &&
                Objects.equals(updatedAt, that.updatedAt) &&
                Objects.equals(period, that.period) &&
                Objects.equals(conversionRate, that.conversionRate) &&
                Objects.equals(costPerLead, that.costPerLead) &&
                Objects.equals(costPerConversion, that.costPerConversion);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, totalSpent, totalLeads, totalConversions, createdAt, updatedAt, period, campaignId, conversionRate, costPerLead, costPerConversion);
    }

    @Override
    public String toString() {
        return "MarketingPerformance{" +
                "id=" + id +
                ", totalSpent=" + totalSpent +
                ", totalLeads=" + totalLeads +
                ", totalConversions=" + totalConversions +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", period='" + period + '\'' +
                ", campaignId=" + campaignId +
                ", conversionRate=" + conversionRate +
                ", costPerLead=" + costPerLead +
                ", costPerConversion=" + costPerConversion +
                '}';
    }
}
