package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing job applications.
 * Corresponds to the 'candidature' table.
 */
public class Candidature {
    private int id;
    private LocalDateTime dateDepot;
    private String cvPath;
    private String lettreMotivation;
    private String statut;
    private String nomCandidat;
    private String emailCandidat;
    private String telephoneCandidat;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Integer offreEmploiId;
    private String experience;
    private String competences;

    public Candidature() {}

    public Candidature(int id, LocalDateTime dateDepot, String cvPath, String lettreMotivation,
                      String statut, String nomCandidat, String emailCandidat, String telephoneCandidat,
                      LocalDateTime createdAt, LocalDateTime updatedAt, Integer offreEmploiId,
                      String experience, String competences) {
        this.id = id;
        this.dateDepot = dateDepot;
        this.cvPath = cvPath;
        this.lettreMotivation = lettreMotivation;
        this.statut = statut;
        this.nomCandidat = nomCandidat;
        this.emailCandidat = emailCandidat;
        this.telephoneCandidat = telephoneCandidat;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.offreEmploiId = offreEmploiId;
        this.experience = experience;
        this.competences = competences;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDateTime getDateDepot() {
        return dateDepot;
    }

    public void setDateDepot(LocalDateTime dateDepot) {
        this.dateDepot = dateDepot;
    }

    public String getCvPath() {
        return cvPath;
    }

    public void setCvPath(String cvPath) {
        this.cvPath = cvPath;
    }

    public String getLettreMotivation() {
        return lettreMotivation;
    }

    public void setLettreMotivation(String lettreMotivation) {
        this.lettreMotivation = lettreMotivation;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getNomCandidat() {
        return nomCandidat;
    }

    public void setNomCandidat(String nomCandidat) {
        this.nomCandidat = nomCandidat;
    }

    public String getEmailCandidat() {
        return emailCandidat;
    }

    public void setEmailCandidat(String emailCandidat) {
        this.emailCandidat = emailCandidat;
    }

    public String getTelephoneCandidat() {
        return telephoneCandidat;
    }

    public void setTelephoneCandidat(String telephoneCandidat) {
        this.telephoneCandidat = telephoneCandidat;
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

    public Integer getOffreEmploiId() {
        return offreEmploiId;
    }

    public void setOffreEmploiId(Integer offreEmploiId) {
        this.offreEmploiId = offreEmploiId;
    }

    public String getExperience() {
        return experience;
    }

    public void setExperience(String experience) {
        this.experience = experience;
    }

    public String getCompetences() {
        return competences;
    }

    public void setCompetences(String competences) {
        this.competences = competences;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Candidature that = (Candidature) o;
        return id == that.id &&
                Objects.equals(dateDepot, that.dateDepot) &&
                Objects.equals(cvPath, that.cvPath) &&
                Objects.equals(lettreMotivation, that.lettreMotivation) &&
                Objects.equals(statut, that.statut) &&
                Objects.equals(nomCandidat, that.nomCandidat) &&
                Objects.equals(emailCandidat, that.emailCandidat) &&
                Objects.equals(telephoneCandidat, that.telephoneCandidat) &&
                Objects.equals(createdAt, that.createdAt) &&
                Objects.equals(updatedAt, that.updatedAt) &&
                Objects.equals(offreEmploiId, that.offreEmploiId) &&
                Objects.equals(experience, that.experience) &&
                Objects.equals(competences, that.competences);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, dateDepot, cvPath, lettreMotivation, statut, nomCandidat, emailCandidat, telephoneCandidat, createdAt, updatedAt, offreEmploiId, experience, competences);
    }

    @Override
    public String toString() {
        return "Candidature{" +
                "id=" + id +
                ", dateDepot=" + dateDepot +
                ", cvPath='" + cvPath + '\'' +
                ", lettreMotivation='" + lettreMotivation + '\'' +
                ", statut='" + statut + '\'' +
                ", nomCandidat='" + nomCandidat + '\'' +
                ", emailCandidat='" + emailCandidat + '\'' +
                ", telephoneCandidat='" + telephoneCandidat + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", offreEmploiId=" + offreEmploiId +
                ", experience='" + experience + '\'' +
                ", competences='" + competences + '\'' +
                '}';
    }
}
