package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

/**
 * Entity representing users in the system.
 * Corresponds to the 'utilisateur' table.
 */
public class Utilisateur {
    private int id;
    private String email;
    private String roles; // JSON string
    private String password;
    private String phoneNumber;
    private boolean isActive;
    private boolean isVerified;
    private LocalDateTime createdAt;
    private LocalDateTime lastLoginAt;
    private String nom;
    private String prenom;
    private String photo;
    private String bio;
    private String expertise;
    private String googleId;
    private String oauthProvider;
    private String verificationToken;
    private LocalDateTime verificationTokenExpiresAt;
    private String resetPasswordToken;
    private LocalDateTime resetPasswordTokenExpiresAt;
    private String smsVerificationCode;
    private LocalDateTime smsCodeExpiresAt;
    private String totpSecret;
    private boolean is2faEnabled;
    private String backupCodes; // JSON string
    private LocalDateTime twoFactorConfirmedAt;
    private LocalDateTime last2faCheckAt;

    public Utilisateur() {}

    public Utilisateur(int id, String email, String roles, String password, String phoneNumber,
                       boolean isActive, boolean isVerified, LocalDateTime createdAt,
                       LocalDateTime lastLoginAt, String nom, String prenom, String photo,
                       String bio, String expertise, String googleId, String oauthProvider,
                       String verificationToken, LocalDateTime verificationTokenExpiresAt,
                       String resetPasswordToken, LocalDateTime resetPasswordTokenExpiresAt,
                       String smsVerificationCode, LocalDateTime smsCodeExpiresAt,
                       String totpSecret, boolean is2faEnabled, String backupCodes,
                       LocalDateTime twoFactorConfirmedAt, LocalDateTime last2faCheckAt) {
        this.id = id;
        this.email = email;
        this.roles = roles;
        this.password = password;
        this.phoneNumber = phoneNumber;
        this.isActive = isActive;
        this.isVerified = isVerified;
        this.createdAt = createdAt;
        this.lastLoginAt = lastLoginAt;
        this.nom = nom;
        this.prenom = prenom;
        this.photo = photo;
        this.bio = bio;
        this.expertise = expertise;
        this.googleId = googleId;
        this.oauthProvider = oauthProvider;
        this.verificationToken = verificationToken;
        this.verificationTokenExpiresAt = verificationTokenExpiresAt;
        this.resetPasswordToken = resetPasswordToken;
        this.resetPasswordTokenExpiresAt = resetPasswordTokenExpiresAt;
        this.smsVerificationCode = smsVerificationCode;
        this.smsCodeExpiresAt = smsCodeExpiresAt;
        this.totpSecret = totpSecret;
        this.is2faEnabled = is2faEnabled;
        this.backupCodes = backupCodes;
        this.twoFactorConfirmedAt = twoFactorConfirmedAt;
        this.last2faCheckAt = last2faCheckAt;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRoles() {
        return roles;
    }

    public void setRoles(String roles) {
        this.roles = roles;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public boolean isVerified() {
        return isVerified;
    }

    public void setVerified(boolean verified) {
        isVerified = verified;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getLastLoginAt() {
        return lastLoginAt;
    }

    public void setLastLoginAt(LocalDateTime lastLoginAt) {
        this.lastLoginAt = lastLoginAt;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public String getExpertise() {
        return expertise;
    }

    public void setExpertise(String expertise) {
        this.expertise = expertise;
    }

    public String getGoogleId() {
        return googleId;
    }

    public void setGoogleId(String googleId) {
        this.googleId = googleId;
    }

    public String getOauthProvider() {
        return oauthProvider;
    }

    public void setOauthProvider(String oauthProvider) {
        this.oauthProvider = oauthProvider;
    }

    public String getVerificationToken() {
        return verificationToken;
    }

    public void setVerificationToken(String verificationToken) {
        this.verificationToken = verificationToken;
    }

    public LocalDateTime getVerificationTokenExpiresAt() {
        return verificationTokenExpiresAt;
    }

    public void setVerificationTokenExpiresAt(LocalDateTime verificationTokenExpiresAt) {
        this.verificationTokenExpiresAt = verificationTokenExpiresAt;
    }

    public String getResetPasswordToken() {
        return resetPasswordToken;
    }

    public void setResetPasswordToken(String resetPasswordToken) {
        this.resetPasswordToken = resetPasswordToken;
    }

    public LocalDateTime getResetPasswordTokenExpiresAt() {
        return resetPasswordTokenExpiresAt;
    }

    public void setResetPasswordTokenExpiresAt(LocalDateTime resetPasswordTokenExpiresAt) {
        this.resetPasswordTokenExpiresAt = resetPasswordTokenExpiresAt;
    }

    public String getSmsVerificationCode() {
        return smsVerificationCode;
    }

    public void setSmsVerificationCode(String smsVerificationCode) {
        this.smsVerificationCode = smsVerificationCode;
    }

    public LocalDateTime getSmsCodeExpiresAt() {
        return smsCodeExpiresAt;
    }

    public void setSmsCodeExpiresAt(LocalDateTime smsCodeExpiresAt) {
        this.smsCodeExpiresAt = smsCodeExpiresAt;
    }

    public String getTotpSecret() {
        return totpSecret;
    }

    public void setTotpSecret(String totpSecret) {
        this.totpSecret = totpSecret;
    }

    public boolean is2faEnabled() {
        return is2faEnabled;
    }

    public void set2faEnabled(boolean is2faEnabled) {
        this.is2faEnabled = is2faEnabled;
    }

    public String getBackupCodes() {
        return backupCodes;
    }

    public void setBackupCodes(String backupCodes) {
        this.backupCodes = backupCodes;
    }

    public LocalDateTime getTwoFactorConfirmedAt() {
        return twoFactorConfirmedAt;
    }

    public void setTwoFactorConfirmedAt(LocalDateTime twoFactorConfirmedAt) {
        this.twoFactorConfirmedAt = twoFactorConfirmedAt;
    }

    public LocalDateTime getLast2faCheckAt() {
        return last2faCheckAt;
    }

    public void setLast2faCheckAt(LocalDateTime last2faCheckAt) {
        this.last2faCheckAt = last2faCheckAt;
    }

    // Utility methods
    public String getFullName() {
        return nom + " " + prenom;
    }

    public boolean isAdmin() {
        return roles != null && roles.contains("ROLE_ADMIN");
    }

    public boolean isProjectManager() {
        return roles != null && roles.contains("ROLE_PROJECT_MANAGER");
    }

    public boolean isEmployee() {
        return roles != null && roles.contains("ROLE_EMPLOYEE");
    }

    public boolean hasGoogleAuth() {
        return googleId != null && !googleId.isEmpty();
    }

    public boolean isVerificationTokenExpired() {
        return verificationTokenExpiresAt != null && LocalDateTime.now().isAfter(verificationTokenExpiresAt);
    }

    public boolean isResetPasswordTokenExpired() {
        return resetPasswordTokenExpiresAt != null && LocalDateTime.now().isAfter(resetPasswordTokenExpiresAt);
    }

    public boolean isSmsCodeExpired() {
        return smsCodeExpiresAt != null && LocalDateTime.now().isAfter(smsCodeExpiresAt);
    }

    public boolean needsVerification() {
        return !isVerified || (verificationToken != null && !isVerificationTokenExpired());
    }

    public void updateLastLogin() {
        this.lastLoginAt = LocalDateTime.now();
    }

    public boolean hasValid2fa() {
        return is2faEnabled && (totpSecret != null || hasBackupCodes());
    }

    public boolean hasBackupCodes() {
        return backupCodes != null && !backupCodes.isEmpty();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Utilisateur that = (Utilisateur) o;
        return id == that.id &&
                isActive == that.isActive &&
                isVerified == that.isVerified &&
                is2faEnabled == that.is2faEnabled &&
                Objects.equals(email, that.email) &&
                Objects.equals(roles, that.roles) &&
                Objects.equals(password, that.password) &&
                Objects.equals(phoneNumber, that.phoneNumber) &&
                Objects.equals(createdAt, that.createdAt) &&
                Objects.equals(lastLoginAt, that.lastLoginAt) &&
                Objects.equals(nom, that.nom) &&
                Objects.equals(prenom, that.prenom) &&
                Objects.equals(photo, that.photo) &&
                Objects.equals(bio, that.bio) &&
                Objects.equals(expertise, that.expertise) &&
                Objects.equals(googleId, that.googleId) &&
                Objects.equals(oauthProvider, that.oauthProvider) &&
                Objects.equals(verificationToken, that.verificationToken) &&
                Objects.equals(verificationTokenExpiresAt, that.verificationTokenExpiresAt) &&
                Objects.equals(resetPasswordToken, that.resetPasswordToken) &&
                Objects.equals(resetPasswordTokenExpiresAt, that.resetPasswordTokenExpiresAt) &&
                Objects.equals(smsVerificationCode, that.smsVerificationCode) &&
                Objects.equals(smsCodeExpiresAt, that.smsCodeExpiresAt) &&
                Objects.equals(totpSecret, that.totpSecret) &&
                Objects.equals(backupCodes, that.backupCodes) &&
                Objects.equals(twoFactorConfirmedAt, that.twoFactorConfirmedAt) &&
                Objects.equals(last2faCheckAt, that.last2faCheckAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, email, roles, password, phoneNumber, isActive, isVerified, createdAt, lastLoginAt, nom, prenom, photo, bio, expertise, googleId, oauthProvider, verificationToken, verificationTokenExpiresAt, resetPasswordToken, resetPasswordTokenExpiresAt, smsVerificationCode, smsCodeExpiresAt, totpSecret, is2faEnabled, backupCodes, twoFactorConfirmedAt, last2faCheckAt);
    }

    @Override
    public String toString() {
        return "Utilisateur{" +
                "id=" + id +
                ", email='" + email + '\'' +
                ", roles='" + roles + '\'' +
                ", password='[PROTECTED]" +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", isActive=" + isActive +
                ", isVerified=" + isVerified +
                ", createdAt=" + createdAt +
                ", lastLoginAt=" + lastLoginAt +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", photo='" + photo + '\'' +
                ", bio='" + bio + '\'' +
                ", expertise='" + expertise + '\'' +
                ", googleId='" + googleId + '\'' +
                ", oauthProvider='" + oauthProvider + '\'' +
                ", verificationToken='[PROTECTED]" +
                ", verificationTokenExpiresAt=" + verificationTokenExpiresAt +
                ", resetPasswordToken='[PROTECTED]" +
                ", resetPasswordTokenExpiresAt=" + resetPasswordTokenExpiresAt +
                ", smsVerificationCode='[PROTECTED]" +
                ", smsCodeExpiresAt=" + smsCodeExpiresAt +
                ", totpSecret='[PROTECTED]" +
                ", is2faEnabled=" + is2faEnabled +
                ", backupCodes='[PROTECTED]" +
                ", twoFactorConfirmedAt=" + twoFactorConfirmedAt +
                ", last2faCheckAt=" + last2faCheckAt +
                '}';
    }
}
