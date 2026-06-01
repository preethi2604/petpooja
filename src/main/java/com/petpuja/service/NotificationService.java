package com.petpuja.service;

import com.petpuja.model.Notification;
import com.petpuja.repository
        .NotificationRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepository
            notificationRepository;

    // =========================
    // CREATE NOTIFICATION
    // =========================
    public Notification createNotification(
            Notification notification) {

        notification.setNotificationTime(
                LocalDateTime.now());

        notification.setIsRead(false);

        return notificationRepository
                .save(notification);
    }

    // =========================
    // GET ALL NOTIFICATIONS
    // =========================
    public List<Notification>
    getAllNotifications() {

        return notificationRepository
                .findAll();
    }

    // =========================
    // GET USER NOTIFICATIONS
    // =========================
    public List<Notification>
    getUserNotifications(
            Long userId) {

        return notificationRepository
                .findByUserId(userId);
    }

    // =========================
    // GET ORDER NOTIFICATIONS
    // =========================
    public List<Notification>
    getOrderNotifications(
            Long orderId) {

        return notificationRepository
                .findByOrderId(orderId);
    }

    // =========================
    // GET UNREAD NOTIFICATIONS
    // =========================
    public List<Notification>
    getUnreadNotifications() {

        return notificationRepository
                .findByIsRead(false);
    }

    // =========================
    // MARK AS READ
    // =========================
    public Notification markAsRead(
            Long notificationId) {

        Notification notification =
                notificationRepository
                        .findById(notificationId)
                        .orElse(null);

        if(notification != null) {

            notification.setIsRead(true);

            return notificationRepository
                    .save(notification);
        }

        return null;
    }
}