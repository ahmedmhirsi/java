package com.smartnexus.entity;

import java.util.Objects;

/**
 * Entity representing poll options.
 * Corresponds to the 'poll_option' table.
 */
public class PollOption {
    private int idOption;
    private String text;
    private int position;
    private int votesCount;
    private int idPoll;
    private boolean isActive;

    public PollOption() {}

    public PollOption(int idOption, String text, int position, int votesCount, int idPoll, boolean isActive) {
        this.idOption = idOption;
        this.text = text;
        this.position = position;
        this.votesCount = votesCount;
        this.idPoll = idPoll;
        this.isActive = isActive;
    }

    // Getters and Setters
    public int getIdOption() {
        return idOption;
    }

    public void setIdOption(int idOption) {
        this.idOption = idOption;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public int getVotesCount() {
        return votesCount;
    }

    public void setVotesCount(int votesCount) {
        this.votesCount = votesCount;
    }

    public int getIdPoll() {
        return idPoll;
    }

    public void setIdPoll(int idPoll) {
        this.idPoll = idPoll;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    // Utility methods
    public void incrementVotes() {
        this.votesCount++;
    }

    public void decrementVotes() {
        if (votesCount > 0) {
            this.votesCount--;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PollOption that = (PollOption) o;
        return idOption == that.idOption &&
                position == that.position &&
                votesCount == that.votesCount &&
                idPoll == that.idPoll &&
                isActive == that.isActive &&
                Objects.equals(text, that.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idOption, text, position, votesCount, idPoll, isActive);
    }

    @Override
    public String toString() {
        return "PollOption{" +
                "idOption=" + idOption +
                ", text='" + text + '\'' +
                ", position=" + position +
                ", votesCount=" + votesCount +
                ", idPoll=" + idPoll +
                ", isActive=" + isActive +
                '}';
    }
}
