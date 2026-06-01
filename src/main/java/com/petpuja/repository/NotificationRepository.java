package com.petpuja.repository;

import com.petpuja.model.Notification;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository
        extends JpaRepository<Notification, Long> {

    // GET USER NOTIFICATIONS
    List<Notification>
    findByUserId(Long userId);

    // GET ORDER NOTIFICATIONS
    List<Notification>
    findByOrderId(Long orderId);

    // UNREAD NOTIFICATIONS
    List<Notification>
    findByIsRead(Boolean isRead);
}