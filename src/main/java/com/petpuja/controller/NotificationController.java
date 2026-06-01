package com.petpuja.controller;

import com.petpuja.model.Notification;
import com.petpuja.service.NotificationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    @Autowired
    private NotificationService
            notificationService;

    // =========================
    // CREATE NOTIFICATION
    // =========================
    @PostMapping
    public Notification createNotification(
            @RequestBody
            Notification notification) {

        return notificationService
                .createNotification(
                        notification);
    }

    // =========================
    // GET ALL NOTIFICATIONS
    // =========================
    @GetMapping
    public List<Notification>
    getAllNotifications() {

        return notificationService
                .getAllNotifications();
    }

    // =========================
    // GET USER NOTIFICATIONS
    // =========================
    @GetMapping("/user/{userId}")
    public List<Notification>
    getUserNotifications(
            @PathVariable Long userId) {

        return notificationService
                .getUserNotifications(userId);
    }

    // =========================
    // GET ORDER NOTIFICATIONS
    // =========================
    @GetMapping("/order/{orderId}")
    public List<Notification>
    getOrderNotifications(
            @PathVariable Long orderId) {

        return notificationService
                .getOrderNotifications(orderId);
    }

    // =========================
    // GET UNREAD NOTIFICATIONS
    // =========================
    @GetMapping("/unread")
    public List<Notification>
    getUnreadNotifications() {

        return notificationService
                .getUnreadNotifications();
    }

    // =========================
    // MARK AS READ
    // =========================
    @PutMapping("/{notificationId}/read")
    public Notification markAsRead(
            @PathVariable
            Long notificationId) {

        return notificationService
                .markAsRead(notificationId);
    }
}