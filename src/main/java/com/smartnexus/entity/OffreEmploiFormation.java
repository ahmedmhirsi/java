package com.smartnexus.entity;

import java.util.Objects;

/**
 * Entity representing the relationship between job offers and required formations.
 * Corresponds to the 'offre_emploi_formation' table.
 */
public class OffreEmploiFormation {
    private int offreEmploiId;
    private int formationId;
    private boolean isRequired;
    private String niveauRequis;

    public OffreEmploiFormation() {}

    public OffreEmploiFormation(int offreEmploiId, int formationId, boolean isRequired, String niveauRequis) {
        this.offreEmploiId = offreEmploiId;
        this.formationId = formationId;
        this.isRequired = isRequired;
        this.niveauRequis = niveauRequis;
    }

    // Getters and Setters
    public int getOffreEmploiId() {
        return offreEmploiId;
    }

    public void setOffreEmploiId(int offreEmploiId) {
        this.offreEmploiId = offreEmploiId;
    }

    public int getFormationId() {
        return formationId;
    }

    public void setFormationId(int formationId) {
        this.formationId = formationId;
    }

    public boolean isRequired() {
        return isRequired;
    }

    public void setRequired(boolean required) {
        isRequired = required;
    }

    public String getNiveauRequis() {
        return niveauRequis;
    }

    public void setNiveauRequis(String niveauRequis) {
        this.niveauRequis = niveauRequis;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        OffreEmploiFormation that = (OffreEmploiFormation) o;
        return offreEmploiId == that.offreEmploiId &&
                formationId == that.formationId &&
                isRequired == that.isRequired &&
                Objects.equals(niveauRequis, that.niveauRequis);
    }

    @Override
    public int hashCode() {
        return Objects.hash(offreEmploiId, formationId, isRequired, niveauRequis);
    }

    @Override
    public String toString() {
        return "OffreEmploiFormation{" +
                "offreEmploiId=" + offreEmploiId +
                ", formationId=" + formationId +
                ", isRequired=" + isRequired +
                ", niveauRequis='" + niveauRequis + '\'' +
                '}';
    }
}
