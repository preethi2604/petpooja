package com.petpuja.model;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long notificationId;

    // USER ID
    private Long userId;

    // ORDER ID
    private Long orderId;

    // MESSAGE
    private String message;

    // TYPE
    // ORDER_READY / PAYMENT_SUCCESS
    private String notificationType;

    // READ STATUS
    private Boolean isRead = false;

    // TIME
    @JsonFormat(
            pattern =
            "dd-MM-yyyy hh:mm a")
    private LocalDateTime notificationTime;

    // =========================
    // GETTERS AND SETTERS
    // =========================

    public Long getNotificationId() {
        return notificationId;
    }

    public void setNotificationId(
            Long notificationId) {

        this.notificationId =
                notificationId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(
            String message) {

        this.message = message;
    }

    public String getNotificationType() {
        return notificationType;
    }

    public void setNotificationType(
            String notificationType) {

        this.notificationType =
                notificationType;
    }

    public Boolean getIsRead() {
        return isRead;
    }

    public void setIsRead(
            Boolean isRead) {

        this.isRead = isRead;
    }

    public LocalDateTime getNotificationTime() {
        return notificationTime;
    }

    public void setNotificationTime(
            LocalDateTime notificationTime) {

        this.notificationTime =
                notificationTime;
    }
}