package com.leon.webchatbackend.Service;

import com.leon.webchatbackend.Model.Notification;
import com.leon.webchatbackend.Model.User;
import com.leon.webchatbackend.Model.Message;
import com.leon.webchatbackend.Repository.NotificationRepository;
import com.leon.webchatbackend.Repository.UserRepository;
import com.leon.webchatbackend.Repository.MessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private MessageRepository messageRepository;

    public List<Notification> getNotificationsByRecipientId(Long recipientId) {
        return notificationRepository.findByRecipientIdOrderByCreatedAtDesc(recipientId);
    }

    public List<Notification> getUnreadNotificationsByRecipientId(Long recipientId) {
        return notificationRepository.findByRecipientIdAndIsReadOrderByCreatedAtDesc(recipientId, false);
    }

    public long getUnreadNotificationsCount(Long recipientId) {
        return notificationRepository.countByRecipientIdAndIsRead(recipientId, false);
    }

    public Notification createNotification(Long recipientId, String content, Long messageId) {
        // Check if recipient exists
        Optional<User> recipient = userRepository.findById(recipientId);
        if (recipient.isEmpty()) {
            throw new RuntimeException("Recipient not found");
        }
        
        // Create new notification
        Notification notification = new Notification();
        notification.setRecipient(recipient.get());
        notification.setContent(content);
        notification.setCreatedAt(LocalDateTime.now());
        notification.setRead(false);
        
        // Set message if provided
        if (messageId != null) {
            Optional<Message> message = messageRepository.findById(messageId);
            if (message.isPresent()) {
                notification.setMessage(message.get());
            }
        }
        
        return notificationRepository.save(notification);
    }

    public Notification markAsRead(Long id) {
        Optional<Notification> notification = notificationRepository.findById(id);
        if (notification.isEmpty()) {
            throw new RuntimeException("Notification not found");
        }
        
        Notification updatedNotification = notification.get();
        updatedNotification.setRead(true);
        
        return notificationRepository.save(updatedNotification);
    }

    public void deleteNotification(Long id) {
        if (!notificationRepository.existsById(id)) {
            throw new RuntimeException("Notification not found");
        }
        notificationRepository.deleteById(id);
    }
}