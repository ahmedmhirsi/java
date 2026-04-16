package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing recordings (meeting recordings, audio/video files).
 * Corresponds to the 'recording' table.
 */
public class Recording {
    private int idRecording;
    private String title;
    private String description;
    private String filePath;
    private String fileType;
    private long fileSize;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String recordedBy;
    private LocalDateTime recordingDate;
    private Integer duration;
    private String status;
    private Integer meetingId;

    public Recording() {}

    public Recording(int idRecording, String title, String description, String filePath, String fileType,
                     long fileSize, LocalDateTime createdAt, LocalDateTime updatedAt, String recordedBy,
                     LocalDateTime recordingDate, Integer duration, String status, Integer meetingId) {
        this.idRecording = idRecording;
        this.title = title;
        this.description = description;
        this.filePath = filePath;
        this.fileType = fileType;
        this.fileSize = fileSize;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.recordedBy = recordedBy;
        this.recordingDate = recordingDate;
        this.duration = duration;
        this.status = status;
        this.meetingId = meetingId;
    }

    // Getters and Setters
    public int getIdRecording() {
        return idRecording;
    }

    public void setIdRecording(int idRecording) {
        this.idRecording = idRecording;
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

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public long getFileSize() {
        return fileSize;
    }

    public void setFileSize(long fileSize) {
        this.fileSize = fileSize;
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

    public String getRecordedBy() {
        return recordedBy;
    }

    public void setRecordedBy(String recordedBy) {
        this.recordedBy = recordedBy;
    }

    public LocalDateTime getRecordingDate() {
        return recordingDate;
    }

    public void setRecordingDate(LocalDateTime recordingDate) {
        this.recordingDate = recordingDate;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getMeetingId() {
        return meetingId;
    }

    public void setMeetingId(Integer meetingId) {
        this.meetingId = meetingId;
    }

    // Utility methods
    public String getFormattedFileSize() {
        if (fileSize < 1024) return fileSize + " B";
        if (fileSize < 1024 * 1024) return String.format("%.1f KB", fileSize / 1024.0);
        if (fileSize < 1024 * 1024 * 1024) return String.format("%.1f MB", fileSize / (1024.0 * 1024));
        return String.format("%.1f GB", fileSize / (1024.0 * 1024 * 1024));
    }

    public String getFormattedDuration() {
        if (duration == null) return "Unknown";
        int hours = duration / 3600;
        int minutes = (duration % 3600) / 60;
        int seconds = duration % 60;
        
        if (hours > 0) {
            return String.format("%d:%02d:%02d", hours, minutes, seconds);
        } else {
            return String.format("%d:%02d", minutes, seconds);
        }
    }

    public boolean isVideo() {
        return fileType != null && (fileType.toLowerCase().contains("video") || 
                                  fileType.toLowerCase().contains("mp4") ||
                                  fileType.toLowerCase().contains("avi") ||
                                  fileType.toLowerCase().contains("mov"));
    }

    public boolean isAudio() {
        return fileType != null && (fileType.toLowerCase().contains("audio") ||
                                  fileType.toLowerCase().contains("mp3") ||
                                  fileType.toLowerCase().contains("wav") ||
                                  fileType.toLowerCase().contains("m4a"));
    }

    public boolean isProcessing() {
        return "Processing".equals(status) || "En traitement".equals(status);
    }

    public boolean isCompleted() {
        return "Completed".equals(status) || "Terminé".equals(status);
    }

    public boolean hasError() {
        return "Error".equals(status) || "Erreur".equals(status);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Recording recording = (Recording) o;
        return idRecording == recording.idRecording &&
                fileSize == recording.fileSize &&
                Objects.equals(title, recording.title) &&
                Objects.equals(description, recording.description) &&
                Objects.equals(filePath, recording.filePath) &&
                Objects.equals(fileType, recording.fileType) &&
                Objects.equals(createdAt, recording.createdAt) &&
                Objects.equals(updatedAt, recording.updatedAt) &&
                Objects.equals(recordedBy, recording.recordedBy) &&
                Objects.equals(recordingDate, recording.recordingDate) &&
                Objects.equals(duration, recording.duration) &&
                Objects.equals(status, recording.status) &&
                Objects.equals(meetingId, recording.meetingId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idRecording, title, description, filePath, fileType, fileSize, createdAt, updatedAt, recordedBy, recordingDate, duration, status, meetingId);
    }

    @Override
    public String toString() {
        return "Recording{" +
                "idRecording=" + idRecording +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", filePath='" + filePath + '\'' +
                ", fileType='" + fileType + '\'' +
                ", fileSize=" + fileSize +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", recordedBy='" + recordedBy + '\'' +
                ", recordingDate=" + recordingDate +
                ", duration=" + duration +
                ", status='" + status + '\'' +
                ", meetingId=" + meetingId +
                '}';
    }
}
