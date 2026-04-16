package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing AI vector embeddings for search and similarity.
 * Corresponds to the 'ai_vector_embedding' table.
 */
public class AiVectorEmbedding {
    private int id;
    private String entityType;
    private int entityId;
    private String vectorData;
    private String embeddingModel;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public AiVectorEmbedding() {}

    public AiVectorEmbedding(int id, String entityType, int entityId, 
                           String vectorData, String embeddingModel, 
                           LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.entityType = entityType;
        this.entityId = entityId;
        this.vectorData = vectorData;
        this.embeddingModel = embeddingModel;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEntityType() {
        return entityType;
    }

    public void setEntityType(String entityType) {
        this.entityType = entityType;
    }

    public int getEntityId() {
        return entityId;
    }

    public void setEntityId(int entityId) {
        this.entityId = entityId;
    }

    public String getVectorData() {
        return vectorData;
    }

    public void setVectorData(String vectorData) {
        this.vectorData = vectorData;
    }

    public String getEmbeddingModel() {
        return embeddingModel;
    }

    public void setEmbeddingModel(String embeddingModel) {
        this.embeddingModel = embeddingModel;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AiVectorEmbedding that = (AiVectorEmbedding) o;
        return id == that.id &&
                entityId == that.entityId &&
                Objects.equals(entityType, that.entityType) &&
                Objects.equals(vectorData, that.vectorData) &&
                Objects.equals(embeddingModel, that.embeddingModel) &&
                Objects.equals(createdAt, that.createdAt) &&
                Objects.equals(updatedAt, that.updatedAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, entityType, entityId, vectorData, embeddingModel, createdAt, updatedAt);
    }

    @Override
    public String toString() {
        return "AiVectorEmbedding{" +
                "id=" + id +
                ", entityType='" + entityType + '\'' +
                ", entityId=" + entityId +
                ", vectorData='" + vectorData + '\'' +
                ", embeddingModel='" + embeddingModel + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
