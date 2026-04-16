package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing AI-generated message insights.
 * Corresponds to the 'ai_message_insight' table.
 */
public class AiMessageInsight {
    private int id;
    private double sentiment;
    private String sentimentLabel;
    private LocalDateTime analyzedAt;
    private Integer messageId;
    private String insights;

    public AiMessageInsight() {}

    public AiMessageInsight(int id, double sentiment, String sentimentLabel, 
                           LocalDateTime analyzedAt, Integer messageId, String insights) {
        this.id = id;
        this.sentiment = sentiment;
        this.sentimentLabel = sentimentLabel;
        this.analyzedAt = analyzedAt;
        this.messageId = messageId;
        this.insights = insights;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getSentiment() {
        return sentiment;
    }

    public void setSentiment(double sentiment) {
        this.sentiment = sentiment;
    }

    public String getSentimentLabel() {
        return sentimentLabel;
    }

    public void setSentimentLabel(String sentimentLabel) {
        this.sentimentLabel = sentimentLabel;
    }

    public LocalDateTime getAnalyzedAt() {
        return analyzedAt;
    }

    public void setAnalyzedAt(LocalDateTime analyzedAt) {
        this.analyzedAt = analyzedAt;
    }

    public Integer getMessageId() {
        return messageId;
    }

    public void setMessageId(Integer messageId) {
        this.messageId = messageId;
    }

    public String getInsights() {
        return insights;
    }

    public void setInsights(String insights) {
        this.insights = insights;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AiMessageInsight that = (AiMessageInsight) o;
        return id == that.id &&
                Double.compare(that.sentiment, sentiment) == 0 &&
                Objects.equals(sentimentLabel, that.sentimentLabel) &&
                Objects.equals(analyzedAt, that.analyzedAt) &&
                Objects.equals(messageId, that.messageId) &&
                Objects.equals(insights, that.insights);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, sentiment, sentimentLabel, analyzedAt, messageId, insights);
    }

    @Override
    public String toString() {
        return "AiMessageInsight{" +
                "id=" + id +
                ", sentiment=" + sentiment +
                ", sentimentLabel='" + sentimentLabel + '\'' +
                ", analyzedAt=" + analyzedAt +
                ", messageId=" + messageId +
                ", insights='" + insights + '\'' +
                '}';
    }
}
