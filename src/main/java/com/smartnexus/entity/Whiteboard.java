package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing whiteboard/canvas for collaborative drawing.
 * Corresponds to the 'whiteboard' table.
 */
public class Whiteboard {
    private int id;
    private String title;
    private String description;
    private String canvasData;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Integer width;
    private Integer height;
    private boolean isPublic;
    private Integer meetingId;

    public Whiteboard() {}

    public Whiteboard(int id, String title, String description, String canvasData,
                      LocalDateTime createdAt, LocalDateTime updatedAt, Integer width,
                      Integer height, boolean isPublic, Integer meetingId) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.canvasData = canvasData;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.width = width;
        this.height = height;
        this.isPublic = isPublic;
        this.meetingId = meetingId;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCanvasData() {
        return canvasData;
    }

    public void setCanvasData(String canvasData) {
        this.canvasData = canvasData;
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

    public Integer getWidth() {
        return width;
    }

    public void setWidth(Integer width) {
        this.width = width;
    }

    public Integer getHeight() {
        return height;
    }

    public void setHeight(Integer height) {
        this.height = height;
    }

    public boolean isPublic() {
        return isPublic;
    }

    public void setPublic(boolean isPublic) {
        this.isPublic = isPublic;
    }

    public Integer getMeetingId() {
        return meetingId;
    }

    public void setMeetingId(Integer meetingId) {
        this.meetingId = meetingId;
    }

    // Utility methods
    public boolean hasCanvasData() {
        return canvasData != null && !canvasData.isEmpty();
    }

    public boolean isLinkedToMeeting() {
        return meetingId != null;
    }

    public boolean hasCustomDimensions() {
        return width != null && height != null;
    }

    public String getDimensions() {
        if (width == null || height == null) return "Default";
        return width + "x" + height;
    }

    public void markAsUpdated() {
        this.updatedAt = LocalDateTime.now();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Whiteboard that = (Whiteboard) o;
        return id == that.id &&
                isPublic == that.isPublic &&
                Objects.equals(title, that.title) &&
                Objects.equals(description, that.description) &&
                Objects.equals(canvasData, that.canvasData) &&
                Objects.equals(createdAt, that.createdAt) &&
                Objects.equals(updatedAt, that.updatedAt) &&
                Objects.equals(width, that.width) &&
                Objects.equals(height, that.height) &&
                Objects.equals(meetingId, that.meetingId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, description, canvasData, createdAt, updatedAt, width, height, isPublic, meetingId);
    }

    @Override
    public String toString() {
        return "Whiteboard{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", canvasData='" + (canvasData != null ? "[CANVAS_DATA]" : null) + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", width=" + width +
                ", height=" + height +
                ", isPublic=" + isPublic +
                ", meetingId=" + meetingId +
                '}';
    }
}
