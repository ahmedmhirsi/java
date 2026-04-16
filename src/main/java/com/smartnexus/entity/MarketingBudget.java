package com.smartnexus.entity;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing marketing budget allocation.
 * Corresponds to the 'marketing_budget' table.
 */
public class MarketingBudget {
    private int id;
    private BigDecimal plannedAmount;
    private BigDecimal actualAmount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String period;
    private String currency;

    public MarketingBudget() {}

    public MarketingBudget(int id, BigDecimal plannedAmount, BigDecimal actualAmount,
                          LocalDateTime createdAt, LocalDateTime updatedAt, 
                          String period, String currency) {
        this.id = id;
        this.plannedAmount = plannedAmount;
        this.actualAmount = actualAmount;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.period = period;
        this.currency = currency;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public BigDecimal getPlannedAmount() {
        return plannedAmount;
    }

    public void setPlannedAmount(BigDecimal plannedAmount) {
        this.plannedAmount = plannedAmount;
    }

    public BigDecimal getActualAmount() {
        return actualAmount;
    }

    public void setActualAmount(BigDecimal actualAmount) {
        this.actualAmount = actualAmount;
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

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    // Utility methods
    public BigDecimal getRemainingBudget() {
        return plannedAmount.subtract(actualAmount);
    }

    public BigDecimal getBudgetUtilizationPercentage() {
        if (plannedAmount.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }
        return actualAmount.divide(plannedAmount, 4, RoundingMode.HALF_UP)
                          .multiply(new BigDecimal("100"));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MarketingBudget that = (MarketingBudget) o;
        return id == that.id &&
                Objects.equals(plannedAmount, that.plannedAmount) &&
                Objects.equals(actualAmount, that.actualAmount) &&
                Objects.equals(createdAt, that.createdAt) &&
                Objects.equals(updatedAt, that.updatedAt) &&
                Objects.equals(period, that.period) &&
                Objects.equals(currency, that.currency);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, plannedAmount, actualAmount, createdAt, updatedAt, period, currency);
    }

    @Override
    public String toString() {
        return "MarketingBudget{" +
                "id=" + id +
                ", plannedAmount=" + plannedAmount +
                ", actualAmount=" + actualAmount +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", period='" + period + '\'' +
                ", currency='" + currency + '\'' +
                '}';
    }
}
