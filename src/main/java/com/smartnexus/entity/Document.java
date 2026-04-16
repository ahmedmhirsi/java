package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing documents in the system.
 * Corresponds to the 'document' table.
 */
public class Document {
    private int id;
    private String originalName;
    private String filename;
    private String mimeType;
    private long size;
    private LocalDateTime uploadedAt;
    private String uploadedBy;
    private String category;
    private String description;
    private String path;
    private boolean isPublic;
    private LocalDateTime updatedAt;

    public Document() {}

    public Document(int id, String originalName, String filename, String mimeType, long size,
                    LocalDateTime uploadedAt, String uploadedBy, String category,
                    String description, String path, boolean isPublic, LocalDateTime updatedAt) {
        this.id = id;
        this.originalName = originalName;
        this.filename = filename;
        this.mimeType = mimeType;
        this.size = size;
        this.uploadedAt = uploadedAt;
        this.uploadedBy = uploadedBy;
        this.category = category;
        this.description = description;
        this.path = path;
        this.isPublic = isPublic;
        this.updatedAt = updatedAt;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getOriginalName() {
        return originalName;
    }

    public void setOriginalName(String originalName) {
        this.originalName = originalName;
    }

    public String getFilename() {
        return filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public String getMimeType() {
        return mimeType;
    }

    public void setMimeType(String mimeType) {
        this.mimeType = mimeType;
    }

    public long getSize() {
        return size;
    }

    public void setSize(long size) {
        this.size = size;
    }

    public LocalDateTime getUploadedAt() {
        return uploadedAt;
    }

    public void setUploadedAt(LocalDateTime uploadedAt) {
        this.uploadedAt = uploadedAt;
    }

    public String getUploadedBy() {
        return uploadedBy;
    }

    public void setUploadedBy(String uploadedBy) {
        this.uploadedBy = uploadedBy;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public boolean isPublic() {
        return isPublic;
    }

    public void setPublic(boolean aPublic) {
        isPublic = aPublic;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    // Utility methods
    public String getFormattedSize() {
        if (size < 1024) return size + " B";
        if (size < 1024 * 1024) return String.format("%.1f KB", size / 1024.0);
        if (size < 1024 * 1024 * 1024) return String.format("%.1f MB", size / (1024.0 * 1024));
        return String.format("%.1f GB", size / (1024.0 * 1024 * 1024));
    }

    public String getFileExtension() {
        if (filename == null || filename.lastIndexOf('.') == -1) return "";
        return filename.substring(filename.lastIndexOf('.') + 1).toLowerCase();
    }

    public boolean isImage() {
        String ext = getFileExtension();
        return ext.equals("jpg") || ext.equals("jpeg") || ext.equals("png") || ext.equals("gif") || ext.equals("bmp");
    }

    public boolean isPDF() {
        return "pdf".equals(getFileExtension());
    }

    public boolean isDocument() {
        String ext = getFileExtension();
        return ext.equals("doc") || ext.equals("docx") || ext.equals("txt") || ext.equals("rtf") || isPDF();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Document document = (Document) o;
        return id == document.id &&
                size == document.size &&
                isPublic == document.isPublic &&
                Objects.equals(originalName, document.originalName) &&
                Objects.equals(filename, document.filename) &&
                Objects.equals(mimeType, document.mimeType) &&
                Objects.equals(uploadedAt, document.uploadedAt) &&
                Objects.equals(uploadedBy, document.uploadedBy) &&
                Objects.equals(category, document.category) &&
                Objects.equals(description, document.description) &&
                Objects.equals(path, document.path) &&
                Objects.equals(updatedAt, document.updatedAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, originalName, filename, mimeType, size, uploadedAt, uploadedBy, category, description, path, isPublic, updatedAt);
    }

    @Override
    public String toString() {
        return "Document{" +
                "id=" + id +
                ", originalName='" + originalName + '\'' +
                ", filename='" + filename + '\'' +
                ", mimeType='" + mimeType + '\'' +
                ", size=" + size +
                ", uploadedAt=" + uploadedAt +
                ", uploadedBy='" + uploadedBy + '\'' +
                ", category='" + category + '\'' +
                ", description='" + description + '\'' +
                ", path='" + path + '\'' +
                ", isPublic=" + isPublic +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
