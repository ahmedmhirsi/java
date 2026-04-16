package com.smartnexus.entity;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Entity representing tasks in project management.
 * Corresponds to the 'tache' table.
 */
public class Tache {
    private int id;
    private String titre;
    private String description;
    private String statut;
    private String priorite;
    private int tempsEstime;
    private Integer tempsReel;
    private int sprintId;
    private Integer assigneeId;
    private Integer ordre;
    private LocalDate dateEcheance;
    private Integer jalonId;

    public Tache() {}

    public Tache(int id, String titre, String description, String statut, String priorite,
                 int tempsEstime, Integer tempsReel, int sprintId, Integer assigneeId,
                 Integer ordre, LocalDate dateEcheance, Integer jalonId) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.statut = statut;
        this.priorite = priorite;
        this.tempsEstime = tempsEstime;
        this.tempsReel = tempsReel;
        this.sprintId = sprintId;
        this.assigneeId = assigneeId;
        this.ordre = ordre;
        this.dateEcheance = dateEcheance;
        this.jalonId = jalonId;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getPriorite() {
        return priorite;
    }

    public void setPriorite(String priorite) {
        this.priorite = priorite;
    }

    public int getTempsEstime() {
        return tempsEstime;
    }

    public void setTempsEstime(int tempsEstime) {
        this.tempsEstime = tempsEstime;
    }

    public Integer getTempsReel() {
        return tempsReel;
    }

    public void setTempsReel(Integer tempsReel) {
        this.tempsReel = tempsReel;
    }

    public int getSprintId() {
        return sprintId;
    }

    public void setSprintId(int sprintId) {
        this.sprintId = sprintId;
    }

    public Integer getAssigneeId() {
        return assigneeId;
    }

    public void setAssigneeId(Integer assigneeId) {
        this.assigneeId = assigneeId;
    }

    public Integer getOrdre() {
        return ordre;
    }

    public void setOrdre(Integer ordre) {
        this.ordre = ordre;
    }

    public LocalDate getDateEcheance() {
        return dateEcheance;
    }

    public void setDateEcheance(LocalDate dateEcheance) {
        this.dateEcheance = dateEcheance;
    }

    public Integer getJalonId() {
        return jalonId;
    }

    public void setJalonId(Integer jalonId) {
        this.jalonId = jalonId;
    }

    // Utility methods
    public boolean isTodo() {
        return "todo".equals(statut);
    }

    public boolean isInProgress() {
        return "in_progress".equals(statut);
    }

    public boolean isDone() {
        return "done".equals(statut);
    }

    public boolean isReview() {
        return "review".equals(statut);
    }

    public boolean isHautePriorite() {
        return "haute".equals(priorite);
    }

    public boolean isMoyennePriorite() {
        return "moyenne".equals(priorite);
    }

    public boolean isBassePriorite() {
        return "basse".equals(priorite);
    }

    public boolean isOverdue() {
        return dateEcheance != null && LocalDate.now().isAfter(dateEcheance) && !isDone();
    }

    public boolean isAssigné() {
        return assigneeId != null;
    }

    public int getEcartTemps() {
        if (tempsReel == null) return 0;
        return tempsReel - tempsEstime;
    }

    public boolean isEnRetard() {
        return getEcartTemps() > 0;
    }

    public boolean estEnAvance() {
        return getEcartTemps() < 0;
    }

    public String getFormattedEcartTemps() {
        int ecart = getEcartTemps();
        if (ecart == 0) return "À temps";
        return (ecart > 0 ? "+" : "") + ecart + "h";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Tache tache = (Tache) o;
        return id == tache.id &&
                tempsEstime == tache.tempsEstime &&
                sprintId == tache.sprintId &&
                Objects.equals(titre, tache.titre) &&
                Objects.equals(description, tache.description) &&
                Objects.equals(statut, tache.statut) &&
                Objects.equals(priorite, tache.priorite) &&
                Objects.equals(tempsReel, tache.tempsReel) &&
                Objects.equals(assigneeId, tache.assigneeId) &&
                Objects.equals(ordre, tache.ordre) &&
                Objects.equals(dateEcheance, tache.dateEcheance) &&
                Objects.equals(jalonId, tache.jalonId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, titre, description, statut, priorite, tempsEstime, tempsReel, sprintId, assigneeId, ordre, dateEcheance, jalonId);
    }

    @Override
    public String toString() {
        return "Tache{" +
                "id=" + id +
                ", titre='" + titre + '\'' +
                ", description='" + description + '\'' +
                ", statut='" + statut + '\'' +
                ", priorite='" + priorite + '\'' +
                ", tempsEstime=" + tempsEstime +
                ", tempsReel=" + tempsReel +
                ", sprintId=" + sprintId +
                ", assigneeId=" + assigneeId +
                ", ordre=" + ordre +
                ", dateEcheance=" + dateEcheance +
                ", jalonId=" + jalonId +
                '}';
    }
}
