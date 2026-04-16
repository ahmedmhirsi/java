package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing AI-generated channel summary.
 * Corresponds to the 'ai_channel_summary' table.
 */
public class AiChannelSummary {
    private int id;
    private String summaryText;
    private int messagesCount;
    private LocalDateTime generatedAt;
    private Integer channelId;

    public AiChannelSummary() {}

    public AiChannelSummary(int id, String summaryText, int messagesCount, 
                           LocalDateTime generatedAt, Integer channelId) {
        this.id = id;
        this.summaryText = summaryText;
        this.messagesCount = messagesCount;
        this.generatedAt = generatedAt;
        this.channelId = channelId;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSummaryText() {
        return summaryText;
    }

    public void setSummaryText(String summaryText) {
        this.summaryText = summaryText;
    }

    public int getMessagesCount() {
        return messagesCount;
    }

    public void setMessagesCount(int messagesCount) {
        this.messagesCount = messagesCount;
    }

    public LocalDateTime getGeneratedAt() {
        return generatedAt;
    }

    public void setGeneratedAt(LocalDateTime generatedAt) {
        this.generatedAt = generatedAt;
    }

    public Integer getChannelId() {
        return channelId;
    }

    public void setChannelId(Integer channelId) {
        this.channelId = channelId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AiChannelSummary that = (AiChannelSummary) o;
        return id == that.id &&
                messagesCount == that.messagesCount &&
                Objects.equals(summaryText, that.summaryText) &&
                Objects.equals(generatedAt, that.generatedAt) &&
                Objects.equals(channelId, that.channelId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, summaryText, messagesCount, generatedAt, channelId);
    }

    @Override
    public String toString() {
        return "AiChannelSummary{" +
                "id=" + id +
                ", summaryText='" + summaryText + '\'' +
                ", messagesCount=" + messagesCount +
                ", generatedAt=" + generatedAt +
                ", channelId=" + channelId +
                '}';
    }
}
