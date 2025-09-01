package com.leon.webchatbackend.Service;

import com.leon.webchatbackend.Model.Message;
import com.leon.webchatbackend.Model.User;
import com.leon.webchatbackend.Model.ChatRoom;
import com.leon.webchatbackend.Repository.MessageRepository;
import com.leon.webchatbackend.Repository.UserRepository;
import com.leon.webchatbackend.Repository.ChatRoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MessageService {

    @Autowired
    private MessageRepository messageRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private ChatRoomRepository chatRoomRepository;

    public List<Message> getMessagesByRoomId(Long roomId) {
        return messageRepository.findByChatRoomIdOrderByTimestampAsc(roomId);
    }

    public List<Message> getMessagesBySenderId(Long senderId) {
        return messageRepository.findBySenderIdOrderByTimestampDesc(senderId);
    }

    public Message sendMessage(Long senderId, Long roomId, String content) {
        // Check if user and room exist
        Optional<User> sender = userRepository.findById(senderId);
        Optional<ChatRoom> room = chatRoomRepository.findById(roomId);
        
        if (sender.isEmpty() || room.isEmpty()) {
            throw new RuntimeException("User or Room not found");
        }
        
        // Create new message
        Message message = new Message();
        message.setContent(content);
        message.setSender(sender.get());
        message.setChatRoom(room.get());
        
        return messageRepository.save(message);
    }

    public void deleteMessage(Long id) {
        if (!messageRepository.existsById(id)) {
            throw new RuntimeException("Message not found");
        }
        messageRepository.deleteById(id);
    }
}