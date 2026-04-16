package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing audit logs for system tracking.
 * Corresponds to the 'audit_log' table.
 */
public class AuditLog {
    private int id;
    private String action;
    private String entityType;
    private Integer entityId;
    private LocalDateTime createdAt;
    private String userId;
    private String userRole;
    private String ipAddress;
    private String userAgent;
    private String oldValue;
    private String newValue;
    private String details;

    public AuditLog() {}

    public AuditLog(int id, String action, String entityType, Integer entityId, LocalDateTime createdAt,
                    String userId, String userRole, String ipAddress, String userAgent,
                    String oldValue, String newValue, String details) {
        this.id = id;
        this.action = action;
        this.entityType = entityType;
        this.entityId = entityId;
        this.createdAt = createdAt;
        this.userId = userId;
        this.userRole = userRole;
        this.ipAddress = ipAddress;
        this.userAgent = userAgent;
        this.oldValue = oldValue;
        this.newValue = newValue;
        this.details = details;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getEntityType() {
        return entityType;
    }

    public void setEntityType(String entityType) {
        this.entityType = entityType;
    }

    public Integer getEntityId() {
        return entityId;
    }

    public void setEntityId(Integer entityId) {
        this.entityId = entityId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserRole() {
        return userRole;
    }

    public void setUserRole(String userRole) {
        this.userRole = userRole;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public String getUserAgent() {
        return userAgent;
    }

    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent;
    }

    public String getOldValue() {
        return oldValue;
    }

    public void setOldValue(String oldValue) {
        this.oldValue = oldValue;
    }

    public String getNewValue() {
        return newValue;
    }

    public void setNewValue(String newValue) {
        this.newValue = newValue;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AuditLog auditLog = (AuditLog) o;
        return id == auditLog.id &&
                Objects.equals(action, auditLog.action) &&
                Objects.equals(entityType, auditLog.entityType) &&
                Objects.equals(entityId, auditLog.entityId) &&
                Objects.equals(createdAt, auditLog.createdAt) &&
                Objects.equals(userId, auditLog.userId) &&
                Objects.equals(userRole, auditLog.userRole) &&
                Objects.equals(ipAddress, auditLog.ipAddress) &&
                Objects.equals(userAgent, auditLog.userAgent) &&
                Objects.equals(oldValue, auditLog.oldValue) &&
                Objects.equals(newValue, auditLog.newValue) &&
                Objects.equals(details, auditLog.details);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, action, entityType, entityId, createdAt, userId, userRole, ipAddress, userAgent, oldValue, newValue, details);
    }

    @Override
    public String toString() {
        return "AuditLog{" +
                "id=" + id +
                ", action='" + action + '\'' +
                ", entityType='" + entityType + '\'' +
                ", entityId=" + entityId +
                ", createdAt=" + createdAt +
                ", userId='" + userId + '\'' +
                ", userRole='" + userRole + '\'' +
                ", ipAddress='" + ipAddress + '\'' +
                ", userAgent='" + userAgent + '\'' +
                ", oldValue='" + oldValue + '\'' +
                ", newValue='" + newValue + '\'' +
                ", details='" + details + '\'' +
                '}';
    }
}
