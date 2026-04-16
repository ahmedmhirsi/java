package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing Doctrine migration versions for database schema management.
 * Corresponds to the 'doctrine_migration_versions' table.
 */
public class DoctrineMigrationVersion {
    private String version;
    private LocalDateTime executedAt;
    private Integer executionTime;

    public DoctrineMigrationVersion() {}

    public DoctrineMigrationVersion(String version, LocalDateTime executedAt, Integer executionTime) {
        this.version = version;
        this.executedAt = executedAt;
        this.executionTime = executionTime;
    }

    // Getters and Setters
    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public LocalDateTime getExecutedAt() {
        return executedAt;
    }

    public void setExecutedAt(LocalDateTime executedAt) {
        this.executedAt = executedAt;
    }

    public Integer getExecutionTime() {
        return executionTime;
    }

    public void setExecutionTime(Integer executionTime) {
        this.executionTime = executionTime;
    }

    // Utility methods
    public boolean isExecuted() {
        return executedAt != null;
    }

    public String getFormattedExecutionTime() {
        if (executionTime == null) return "Unknown";
        if (executionTime < 1000) return executionTime + " ms";
        if (executionTime < 60000) return String.format("%.2f s", executionTime / 1000.0);
        return String.format("%.2f min", executionTime / 60000.0);
    }

    public boolean isSlowMigration() {
        return executionTime != null && executionTime > 5000; // More than 5 seconds
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DoctrineMigrationVersion that = (DoctrineMigrationVersion) o;
        return Objects.equals(version, that.version) &&
                Objects.equals(executedAt, that.executedAt) &&
                Objects.equals(executionTime, that.executionTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(version, executedAt, executionTime);
    }

    @Override
    public String toString() {
        return "DoctrineMigrationVersion{" +
                "version='" + version + '\'' +
                ", executedAt=" + executedAt +
                ", executionTime=" + executionTime +
                '}';
    }
}
