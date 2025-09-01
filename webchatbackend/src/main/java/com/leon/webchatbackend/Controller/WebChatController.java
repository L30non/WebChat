package com.leon.webchatbackend.Controller;

import com.leon.webchatbackend.Model.ChatParticipant;
import com.leon.webchatbackend.Model.ChatRoom;
import com.leon.webchatbackend.Model.Message;
import com.leon.webchatbackend.Model.Notification;
import com.leon.webchatbackend.Model.User;
import com.leon.webchatbackend.Service.ChatParticipantService;
import com.leon.webchatbackend.Service.ChatRoomService;
import com.leon.webchatbackend.Service.MessageService;
import com.leon.webchatbackend.Service.NotificationService;
import com.leon.webchatbackend.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class WebChatController {

    @Autowired
    private ChatParticipantService chatParticipantService;
    
    @Autowired
    private ChatRoomService chatRoomService;
    
    @Autowired
    private MessageService messageService;
    
    @Autowired
    private NotificationService notificationService;
    
    @Autowired
    private UserService userService;

    // User endpoints
    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }
    
    @GetMapping("/users/{id}")
    public User getUserById(@PathVariable Long id) {
        Optional<User> user = userService.getUserById(id);
        if (user.isEmpty()) {
            throw new RuntimeException("User not found");
        }
        return user.get();
    }

    // ChatRoom endpoints
    @GetMapping("/rooms")
    public List<ChatRoom> getAllChatRooms() {
        return chatRoomService.getAllChatRooms();
    }
    
    @PostMapping("/rooms")
    public ChatRoom createChatRoom(@RequestParam String name) {
        return chatRoomService.createChatRoom(name);
    }

    // ChatParticipant endpoints
    @GetMapping("/rooms/{roomId}/participants")
    public List<ChatParticipant> getParticipantsByRoomId(@PathVariable Long roomId) {
        return chatParticipantService.getParticipantsByRoomId(roomId);
    }
    
    @PostMapping("/rooms/{roomId}/participants")
    public ChatParticipant addParticipantToRoom(@PathVariable Long roomId, @RequestParam Long userId) {
        return chatParticipantService.addParticipantToRoom(userId, roomId);
    }

    // Message endpoints
    @GetMapping("/rooms/{roomId}/messages")
    public List<Message> getMessagesByRoomId(@PathVariable Long roomId) {
        return messageService.getMessagesByRoomId(roomId);
    }
    
    @PostMapping("/rooms/{roomId}/messages")
    public Message sendMessage(@PathVariable Long roomId, @RequestParam Long senderId, @RequestParam String content) {
        return messageService.sendMessage(senderId, roomId, content);
    }

    // Notification endpoints
    @GetMapping("/users/{userId}/notifications")
    public List<Notification> getNotificationsByRecipientId(@PathVariable Long userId) {
        return notificationService.getNotificationsByRecipientId(userId);
    }
    
    @GetMapping("/users/{userId}/notifications/unread")
    public List<Notification> getUnreadNotificationsByRecipientId(@PathVariable Long userId) {
        return notificationService.getUnreadNotificationsByRecipientId(userId);
    }
    
    @PutMapping("/notifications/{id}/read")
    public Notification markNotificationAsRead(@PathVariable Long id) {
        return notificationService.markAsRead(id);
    }
}