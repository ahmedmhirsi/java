package com.smartnexus.entity;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Entity representing time tracking entries.
 * Corresponds to the 'journal_temps' table.
 */
public class JournalTemps {
    private int id;
    private LocalDate date;
    private int duree;
    private String description;
    private String projet;
    private String employe;
    private String typeActivite;
    private Integer projetId;
    private String tache;

    public JournalTemps() {}

    public JournalTemps(int id, LocalDate date, int duree, String description, String projet,
                       String employe, String typeActivite, Integer projetId, String tache) {
        this.id = id;
        this.date = date;
        this.duree = duree;
        this.description = description;
        this.projet = projet;
        this.employe = employe;
        this.typeActivite = typeActivite;
        this.projetId = projetId;
        this.tache = tache;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public int getDuree() {
        return duree;
    }

    public void setDuree(int duree) {
        this.duree = duree;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getProjet() {
        return projet;
    }

    public void setProjet(String projet) {
        this.projet = projet;
    }

    public String getEmploye() {
        return employe;
    }

    public void setEmploye(String employe) {
        this.employe = employe;
    }

    public String getTypeActivite() {
        return typeActivite;
    }

    public void setTypeActivite(String typeActivite) {
        this.typeActivite = typeActivite;
    }

    public Integer getProjetId() {
        return projetId;
    }

    public void setProjetId(Integer projetId) {
        this.projetId = projetId;
    }

    public String getTache() {
        return tache;
    }

    public void setTache(String tache) {
        this.tache = tache;
    }

    // Utility methods
    public double getDureeEnHeures() {
        return duree / 60.0;
    }

    public String getDureeFormatee() {
        int heures = duree / 60;
        int minutes = duree % 60;
        return String.format("%dh %dm", heures, minutes);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        JournalTemps that = (JournalTemps) o;
        return id == that.id &&
                duree == that.duree &&
                Objects.equals(date, that.date) &&
                Objects.equals(description, that.description) &&
                Objects.equals(projet, that.projet) &&
                Objects.equals(employe, that.employe) &&
                Objects.equals(typeActivite, that.typeActivite) &&
                Objects.equals(projetId, that.projetId) &&
                Objects.equals(tache, that.tache);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, date, duree, description, projet, employe, typeActivite, projetId, tache);
    }

    @Override
    public String toString() {
        return "JournalTemps{" +
                "id=" + id +
                ", date=" + date +
                ", duree=" + duree +
                ", description='" + description + '\'' +
                ", projet='" + projet + '\'' +
                ", employe='" + employe + '\'' +
                ", typeActivite='" + typeActivite + '\'' +
                ", projetId=" + projetId +
                ", tache='" + tache + '\'' +
                '}';
    }
}
