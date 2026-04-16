package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing messenger messages (external messaging integration).
 * Corresponds to the 'messenger_messages' table.
 */
public class MessengerMessages {
    private long id;
    private String body;
    private String headers;
    private String attributes;
    private LocalDateTime createdAt;
    private String messageType;
    private String sender;
    private String recipient;
    private String status;
    private LocalDateTime deliveredAt;
    private LocalDateTime readAt;
    private String messageId;
    private String threadId;
    private String platform;

    public MessengerMessages() {}

    public MessengerMessages(long id, String body, String headers, String attributes,
                            LocalDateTime createdAt, String messageType, String sender,
                            String recipient, String status, LocalDateTime deliveredAt,
                            LocalDateTime readAt, String messageId, String threadId, String platform) {
        this.id = id;
        this.body = body;
        this.headers = headers;
        this.attributes = attributes;
        this.createdAt = createdAt;
        this.messageType = messageType;
        this.sender = sender;
        this.recipient = recipient;
        this.status = status;
        this.deliveredAt = deliveredAt;
        this.readAt = readAt;
        this.messageId = messageId;
        this.threadId = threadId;
        this.platform = platform;
    }

    // Getters and Setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public String getHeaders() {
        return headers;
    }

    public void setHeaders(String headers) {
        this.headers = headers;
    }

    public String getAttributes() {
        return attributes;
    }

    public void setAttributes(String attributes) {
        this.attributes = attributes;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getMessageType() {
        return messageType;
    }

    public void setMessageType(String messageType) {
        this.messageType = messageType;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getDeliveredAt() {
        return deliveredAt;
    }

    public void setDeliveredAt(LocalDateTime deliveredAt) {
        this.deliveredAt = deliveredAt;
    }

    public LocalDateTime getReadAt() {
        return readAt;
    }

    public void setReadAt(LocalDateTime readAt) {
        this.readAt = readAt;
    }

    public String getMessageId() {
        return messageId;
    }

    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }

    public String getThreadId() {
        return threadId;
    }

    public void setThreadId(String threadId) {
        this.threadId = threadId;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    // Utility methods
    public boolean isDelivered() {
        return deliveredAt != null;
    }

    public boolean isRead() {
        return readAt != null;
    }

    public boolean isPending() {
        return "Pending".equals(status) || "En attente".equals(status);
    }

    public boolean isFailed() {
        return "Failed".equals(status) || "Échoué".equals(status);
    }

    public boolean isSent() {
        return "Sent".equals(status) || "Envoyé".equals(status);
    }

    public boolean isIncoming() {
        return "Incoming".equals(messageType) || "Entrant".equals(messageType);
    }

    public boolean isOutgoing() {
        return "Outgoing".equals(messageType) || "Sortant".equals(messageType);
    }

    public long getDeliveryTimeInMs() {
        if (deliveredAt == null || createdAt == null) return -1;
        return java.time.Duration.between(createdAt, deliveredAt).toMillis();
    }

    public long getReadTimeInMs() {
        if (readAt == null || createdAt == null) return -1;
        return java.time.Duration.between(createdAt, readAt).toMillis();
    }

    public void markAsDelivered() {
        this.deliveredAt = LocalDateTime.now();
        this.status = "Delivered";
    }

    public void markAsRead() {
        this.readAt = LocalDateTime.now();
        if (this.deliveredAt == null) {
            this.deliveredAt = LocalDateTime.now();
        }
        this.status = "Read";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MessengerMessages that = (MessengerMessages) o;
        return id == that.id &&
                Objects.equals(body, that.body) &&
                Objects.equals(headers, that.headers) &&
                Objects.equals(attributes, that.attributes) &&
                Objects.equals(createdAt, that.createdAt) &&
                Objects.equals(messageType, that.messageType) &&
                Objects.equals(sender, that.sender) &&
                Objects.equals(recipient, that.recipient) &&
                Objects.equals(status, that.status) &&
                Objects.equals(deliveredAt, that.deliveredAt) &&
                Objects.equals(readAt, that.readAt) &&
                Objects.equals(messageId, that.messageId) &&
                Objects.equals(threadId, that.threadId) &&
                Objects.equals(platform, that.platform);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, body, headers, attributes, createdAt, messageType, sender, recipient, status, deliveredAt, readAt, messageId, threadId, platform);
    }

    @Override
    public String toString() {
        return "MessengerMessages{" +
                "id=" + id +
                ", body='" + body + '\'' +
                ", headers='" + headers + '\'' +
                ", attributes='" + attributes + '\'' +
                ", createdAt=" + createdAt +
                ", messageType='" + messageType + '\'' +
                ", sender='" + sender + '\'' +
                ", recipient='" + recipient + '\'' +
                ", status='" + status + '\'' +
                ", deliveredAt=" + deliveredAt +
                ", readAt=" + readAt +
                ", messageId='" + messageId + '\'' +
                ", threadId='" + threadId + '\'' +
                ", platform='" + platform + '\'' +
                '}';
    }
}
