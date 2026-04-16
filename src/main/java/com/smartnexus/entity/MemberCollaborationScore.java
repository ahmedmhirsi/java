package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing individual member collaboration scores.
 * Corresponds to the 'member_collaboration_score' table.
 */
public class MemberCollaborationScore {
    private int id;
    private String memberName;
    private double individualScore;
    private int messagesSent;
    private int meetingsAttended;
    private int votesCast;
    private int aiAssistsUsed;
    private String badges;
    private int snapshotId;
    private LocalDateTime lastActive;

    public MemberCollaborationScore() {}

    public MemberCollaborationScore(int id, String memberName, double individualScore,
                                   int messagesSent, int meetingsAttended, int votesCast,
                                   int aiAssistsUsed, String badges, int snapshotId, 
                                   LocalDateTime lastActive) {
        this.id = id;
        this.memberName = memberName;
        this.individualScore = individualScore;
        this.messagesSent = messagesSent;
        this.meetingsAttended = meetingsAttended;
        this.votesCast = votesCast;
        this.aiAssistsUsed = aiAssistsUsed;
        this.badges = badges;
        this.snapshotId = snapshotId;
        this.lastActive = lastActive;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }

    public double getIndividualScore() {
        return individualScore;
    }

    public void setIndividualScore(double individualScore) {
        this.individualScore = individualScore;
    }

    public int getMessagesSent() {
        return messagesSent;
    }

    public void setMessagesSent(int messagesSent) {
        this.messagesSent = messagesSent;
    }

    public int getMeetingsAttended() {
        return meetingsAttended;
    }

    public void setMeetingsAttended(int meetingsAttended) {
        this.meetingsAttended = meetingsAttended;
    }

    public int getVotesCast() {
        return votesCast;
    }

    public void setVotesCast(int votesCast) {
        this.votesCast = votesCast;
    }

    public int getAiAssistsUsed() {
        return aiAssistsUsed;
    }

    public void setAiAssistsUsed(int aiAssistsUsed) {
        this.aiAssistsUsed = aiAssistsUsed;
    }

    public String getBadges() {
        return badges;
    }

    public void setBadges(String badges) {
        this.badges = badges;
    }

    public int getSnapshotId() {
        return snapshotId;
    }

    public void setSnapshotId(int snapshotId) {
        this.snapshotId = snapshotId;
    }

    public LocalDateTime getLastActive() {
        return lastActive;
    }

    public void setLastActive(LocalDateTime lastActive) {
        this.lastActive = lastActive;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MemberCollaborationScore that = (MemberCollaborationScore) o;
        return id == that.id &&
                Double.compare(that.individualScore, individualScore) == 0 &&
                messagesSent == that.messagesSent &&
                meetingsAttended == that.meetingsAttended &&
                votesCast == that.votesCast &&
                aiAssistsUsed == that.aiAssistsUsed &&
                snapshotId == that.snapshotId &&
                Objects.equals(memberName, that.memberName) &&
                Objects.equals(badges, that.badges) &&
                Objects.equals(lastActive, that.lastActive);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, memberName, individualScore, messagesSent, meetingsAttended, votesCast, aiAssistsUsed, badges, snapshotId, lastActive);
    }

    @Override
    public String toString() {
        return "MemberCollaborationScore{" +
                "id=" + id +
                ", memberName='" + memberName + '\'' +
                ", individualScore=" + individualScore +
                ", messagesSent=" + messagesSent +
                ", meetingsAttended=" + meetingsAttended +
                ", votesCast=" + votesCast +
                ", aiAssistsUsed=" + aiAssistsUsed +
                ", badges='" + badges + '\'' +
                ", snapshotId=" + snapshotId +
                ", lastActive=" + lastActive +
                '}';
    }
}
