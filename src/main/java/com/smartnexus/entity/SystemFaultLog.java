package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing system fault logs for error tracking.
 * Corresponds to the 'system_fault_log' table.
 */
public class SystemFaultLog {
    private int id;
    private String serviceName;
    private String failureType;
    private String errorMessage;
    private String payload;
    private boolean isCritical;
    private LocalDateTime createdAt;

    public SystemFaultLog() {}

    public SystemFaultLog(int id, String serviceName, String failureType, String errorMessage,
                          String payload, boolean isCritical, LocalDateTime createdAt) {
        this.id = id;
        this.serviceName = serviceName;
        this.failureType = failureType;
        this.errorMessage = errorMessage;
        this.payload = payload;
        this.isCritical = isCritical;
        this.createdAt = createdAt;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getFailureType() {
        return failureType;
    }

    public void setFailureType(String failureType) {
        this.failureType = failureType;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public String getPayload() {
        return payload;
    }

    public void setPayload(String payload) {
        this.payload = payload;
    }

    public boolean isCritical() {
        return isCritical;
    }

    public void setCritical(boolean critical) {
        isCritical = critical;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    // Utility methods
    public boolean isManualSimulation() {
        return "ManualSimulation".equals(failureType) || "Test".equals(failureType);
    }

    public boolean isSentimentAnalysisError() {
        return "SentimentAnalysis".equals(failureType);
    }

    public boolean isOpenRouterService() {
        return "OpenRouter".equals(serviceName);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SystemFaultLog that = (SystemFaultLog) o;
        return id == that.id &&
                isCritical == that.isCritical &&
                Objects.equals(serviceName, that.serviceName) &&
                Objects.equals(failureType, that.failureType) &&
                Objects.equals(errorMessage, that.errorMessage) &&
                Objects.equals(payload, that.payload) &&
                Objects.equals(createdAt, that.createdAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, serviceName, failureType, errorMessage, payload, isCritical, createdAt);
    }

    @Override
    public String toString() {
        return "SystemFaultLog{" +
                "id=" + id +
                ", serviceName='" + serviceName + '\'' +
                ", failureType='" + failureType + '\'' +
                ", errorMessage='" + errorMessage + '\'' +
                ", payload='" + payload + '\'' +
                ", isCritical=" + isCritical +
                ", createdAt=" + createdAt +
                '}';
    }
}
