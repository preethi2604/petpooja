package com.petpuja.dto;

import java.time.LocalDateTime;

public class NotificationDTO {

    private Long notificationId;

    private Long userId;

    private Long orderId;

    private String message;

    private String notificationType;

    private Boolean isRead;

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