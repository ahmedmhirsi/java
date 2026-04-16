package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing a meeting in the SmartNexus system.
 * Corresponds to the 'meeting' table in the database.
 */
public class Meeting {
    private int idMeeting;
    private String titre;
    private LocalDateTime dateDebut;
    private int duree;
    private String agenda;
    private String statut;
    private String googleMeetLink;
    private Integer idChannelVocal;
    private Integer idChannelMessage;

    public Meeting() {}

    public Meeting(int idMeeting, String titre, LocalDateTime dateDebut, int duree, 
                   String agenda, String statut, String googleMeetLink, 
                   Integer idChannelVocal, Integer idChannelMessage) {
        this.idMeeting = idMeeting;
        this.titre = titre;
        this.dateDebut = dateDebut;
        this.duree = duree;
        this.agenda = agenda;
        this.statut = statut;
        this.googleMeetLink = googleMeetLink;
        this.idChannelVocal = idChannelVocal;
        this.idChannelMessage = idChannelMessage;
    }

    // Getters and Setters
    public int getIdMeeting() {
        return idMeeting;
    }

    public void setIdMeeting(int idMeeting) {
        this.idMeeting = idMeeting;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public LocalDateTime getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDateTime dateDebut) {
        this.dateDebut = dateDebut;
    }

    public int getDuree() {
        return duree;
    }

    public void setDuree(int duree) {
        this.duree = duree;
    }

    public String getAgenda() {
        return agenda;
    }

    public void setAgenda(String agenda) {
        this.agenda = agenda;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getGoogleMeetLink() {
        return googleMeetLink;
    }

    public void setGoogleMeetLink(String googleMeetLink) {
        this.googleMeetLink = googleMeetLink;
    }

    public Integer getIdChannelVocal() {
        return idChannelVocal;
    }

    public void setIdChannelVocal(Integer idChannelVocal) {
        this.idChannelVocal = idChannelVocal;
    }

    public Integer getIdChannelMessage() {
        return idChannelMessage;
    }

    public void setIdChannelMessage(Integer idChannelMessage) {
        this.idChannelMessage = idChannelMessage;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Meeting meeting = (Meeting) o;
        return idMeeting == meeting.idMeeting &&
                duree == meeting.duree &&
                Objects.equals(titre, meeting.titre) &&
                Objects.equals(dateDebut, meeting.dateDebut) &&
                Objects.equals(agenda, meeting.agenda) &&
                Objects.equals(statut, meeting.statut) &&
                Objects.equals(googleMeetLink, meeting.googleMeetLink) &&
                Objects.equals(idChannelVocal, meeting.idChannelVocal) &&
                Objects.equals(idChannelMessage, meeting.idChannelMessage);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idMeeting, titre, dateDebut, duree, agenda, statut, 
                           googleMeetLink, idChannelVocal, idChannelMessage);
    }

    @Override
    public String toString() {
        return "Meeting{" +
                "idMeeting=" + idMeeting +
                ", titre='" + titre + '\'' +
                ", dateDebut=" + dateDebut +
                ", duree=" + duree +
                ", agenda='" + agenda + '\'' +
                ", statut='" + statut + '\'' +
                ", googleMeetLink='" + googleMeetLink + '\'' +
                ", idChannelVocal=" + idChannelVocal +
                ", idChannelMessage=" + idChannelMessage +
                '}';
    }
}
