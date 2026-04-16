package com.smartnexus.entity;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity representing bookings/reservations.
 * Corresponds to the 'booking' table.
 */
public class Booking {
    private int id;
    private String clientName;
    private String clientEmail;
    private LocalDateTime bookingDate;
    private LocalDateTime eventDate;
    private String serviceType;
    private String status;
    private Double amount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String notes;
    private String phoneNumber;
    private String location;

    public Booking() {}

    public Booking(int id, String clientName, String clientEmail, LocalDateTime bookingDate,
                   LocalDateTime eventDate, String serviceType, String status, Double amount,
                   LocalDateTime createdAt, LocalDateTime updatedAt, String notes,
                   String phoneNumber, String location) {
        this.id = id;
        this.clientName = clientName;
        this.clientEmail = clientEmail;
        this.bookingDate = bookingDate;
        this.eventDate = eventDate;
        this.serviceType = serviceType;
        this.status = status;
        this.amount = amount;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.notes = notes;
        this.phoneNumber = phoneNumber;
        this.location = location;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public String getClientEmail() {
        return clientEmail;
    }

    public void setClientEmail(String clientEmail) {
        this.clientEmail = clientEmail;
    }

    public LocalDateTime getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(LocalDateTime bookingDate) {
        this.bookingDate = bookingDate;
    }

    public LocalDateTime getEventDate() {
        return eventDate;
    }

    public void setEventDate(LocalDateTime eventDate) {
        this.eventDate = eventDate;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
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

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    // Utility methods
    public boolean isConfirmed() {
        return "Confirmed".equals(status) || "Confirmé".equals(status);
    }

    public boolean isCancelled() {
        return "Cancelled".equals(status) || "Annulé".equals(status);
    }

    public boolean isPending() {
        return "Pending".equals(status) || "En attente".equals(status);
    }

    public boolean isCompleted() {
        return "Completed".equals(status) || "Terminé".equals(status);
    }

    public boolean isUpcoming() {
        return eventDate != null && LocalDateTime.now().isBefore(eventDate);
    }

    public boolean isPastDue() {
        return eventDate != null && LocalDateTime.now().isAfter(eventDate);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Booking booking = (Booking) o;
        return id == booking.id &&
                Objects.equals(clientName, booking.clientName) &&
                Objects.equals(clientEmail, booking.clientEmail) &&
                Objects.equals(bookingDate, booking.bookingDate) &&
                Objects.equals(eventDate, booking.eventDate) &&
                Objects.equals(serviceType, booking.serviceType) &&
                Objects.equals(status, booking.status) &&
                Objects.equals(amount, booking.amount) &&
                Objects.equals(createdAt, booking.createdAt) &&
                Objects.equals(updatedAt, booking.updatedAt) &&
                Objects.equals(notes, booking.notes) &&
                Objects.equals(phoneNumber, booking.phoneNumber) &&
                Objects.equals(location, booking.location);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, clientName, clientEmail, bookingDate, eventDate, serviceType, status, amount, createdAt, updatedAt, notes, phoneNumber, location);
    }

    @Override
    public String toString() {
        return "Booking{" +
                "id=" + id +
                ", clientName='" + clientName + '\'' +
                ", clientEmail='" + clientEmail + '\'' +
                ", bookingDate=" + bookingDate +
                ", eventDate=" + eventDate +
                ", serviceType='" + serviceType + '\'' +
                ", status='" + status + '\'' +
                ", amount=" + amount +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", notes='" + notes + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", location='" + location + '\'' +
                '}';
    }
}
