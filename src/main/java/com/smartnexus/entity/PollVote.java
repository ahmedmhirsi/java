package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing poll votes.
 * Corresponds to the 'poll_vote' table.
 */
public class PollVote {
    private int idVote;
    private LocalDateTime votedAt;
    private String ipAddress;
    private int idPoll;
    private int idOption;
    private String voterName;
    private String userAgent;

    public PollVote() {}

    public PollVote(int idVote, LocalDateTime votedAt, String ipAddress, int idPoll, int idOption,
                    String voterName, String userAgent) {
        this.idVote = idVote;
        this.votedAt = votedAt;
        this.ipAddress = ipAddress;
        this.idPoll = idPoll;
        this.idOption = idOption;
        this.voterName = voterName;
        this.userAgent = userAgent;
    }

    // Getters and Setters
    public int getIdVote() {
        return idVote;
    }

    public void setIdVote(int idVote) {
        this.idVote = idVote;
    }

    public LocalDateTime getVotedAt() {
        return votedAt;
    }

    public void setVotedAt(LocalDateTime votedAt) {
        this.votedAt = votedAt;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public int getIdPoll() {
        return idPoll;
    }

    public void setIdPoll(int idPoll) {
        this.idPoll = idPoll;
    }

    public int getIdOption() {
        return idOption;
    }

    public void setIdOption(int idOption) {
        this.idOption = idOption;
    }

    public String getVoterName() {
        return voterName;
    }

    public void setVoterName(String voterName) {
        this.voterName = voterName;
    }

    public String getUserAgent() {
        return userAgent;
    }

    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PollVote pollVote = (PollVote) o;
        return idVote == pollVote.idVote &&
                idPoll == pollVote.idPoll &&
                idOption == pollVote.idOption &&
                Objects.equals(votedAt, pollVote.votedAt) &&
                Objects.equals(ipAddress, pollVote.ipAddress) &&
                Objects.equals(voterName, pollVote.voterName) &&
                Objects.equals(userAgent, pollVote.userAgent);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idVote, votedAt, ipAddress, idPoll, idOption, voterName, userAgent);
    }

    @Override
    public String toString() {
        return "PollVote{" +
                "idVote=" + idVote +
                ", votedAt=" + votedAt +
                ", ipAddress='" + ipAddress + '\'' +
                ", idPoll=" + idPoll +
                ", idOption=" + idOption +
                ", voterName='" + voterName + '\'' +
                ", userAgent='" + userAgent + '\'' +
                '}';
    }
}
