package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing a message in the SmartNexus system.
 * Corresponds to the 'message' table in the database.
 */
public class Message {
    private int idMessage;
    private String contenu;
    private LocalDateTime dateEnvoi;
    private String statut;
    private String visibility;
    private String attachment;
    private String attachmentType;
    private int idChannel;
    private LocalDateTime deletedAt;
    private boolean isModerated;
    private String authorName;
    private String type;

    public Message() {}

    public Message(int idMessage, String contenu, LocalDateTime dateEnvoi, String statut,
                   String visibility, String attachment, String attachmentType, int idChannel,
                   LocalDateTime deletedAt, boolean isModerated, String authorName, String type) {
        this.idMessage = idMessage;
        this.contenu = contenu;
        this.dateEnvoi = dateEnvoi;
        this.statut = statut;
        this.visibility = visibility;
        this.attachment = attachment;
        this.attachmentType = attachmentType;
        this.idChannel = idChannel;
        this.deletedAt = deletedAt;
        this.isModerated = isModerated;
        this.authorName = authorName;
        this.type = type;
    }

    // Getters and Setters
    public int getIdMessage() {
        return idMessage;
    }

    public void setIdMessage(int idMessage) {
        this.idMessage = idMessage;
    }

    public String getContenu() {
        return contenu;
    }

    public void setContenu(String contenu) {
        this.contenu = contenu;
    }

    public LocalDateTime getDateEnvoi() {
        return dateEnvoi;
    }

    public void setDateEnvoi(LocalDateTime dateEnvoi) {
        this.dateEnvoi = dateEnvoi;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getVisibility() {
        return visibility;
    }

    public void setVisibility(String visibility) {
        this.visibility = visibility;
    }

    public String getAttachment() {
        return attachment;
    }

    public void setAttachment(String attachment) {
        this.attachment = attachment;
    }

    public String getAttachmentType() {
        return attachmentType;
    }

    public void setAttachmentType(String attachmentType) {
        this.attachmentType = attachmentType;
    }

    public int getIdChannel() {
        return idChannel;
    }

    public void setIdChannel(int idChannel) {
        this.idChannel = idChannel;
    }

    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(LocalDateTime deletedAt) {
        this.deletedAt = deletedAt;
    }

    public boolean isModerated() {
        return isModerated;
    }

    public void setModerated(boolean moderated) {
        isModerated = moderated;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Message message = (Message) o;
        return idMessage == message.idMessage &&
                idChannel == message.idChannel &&
                isModerated == message.isModerated &&
                Objects.equals(contenu, message.contenu) &&
                Objects.equals(dateEnvoi, message.dateEnvoi) &&
                Objects.equals(statut, message.statut) &&
                Objects.equals(visibility, message.visibility) &&
                Objects.equals(attachment, message.attachment) &&
                Objects.equals(attachmentType, message.attachmentType) &&
                Objects.equals(deletedAt, message.deletedAt) &&
                Objects.equals(authorName, message.authorName) &&
                Objects.equals(type, message.type);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idMessage, contenu, dateEnvoi, statut, visibility, 
                           attachment, attachmentType, idChannel, deletedAt, 
                           isModerated, authorName, type);
    }

    @Override
    public String toString() {
        return "Message{" +
                "idMessage=" + idMessage +
                ", contenu='" + contenu + '\'' +
                ", dateEnvoi=" + dateEnvoi +
                ", statut='" + statut + '\'' +
                ", visibility='" + visibility + '\'' +
                ", attachment='" + attachment + '\'' +
                ", attachmentType='" + attachmentType + '\'' +
                ", idChannel=" + idChannel +
                ", deletedAt=" + deletedAt +
                ", isModerated=" + isModerated +
                ", authorName='" + authorName + '\'' +
                ", type='" + type + '\'' +
                '}';
    }
}
