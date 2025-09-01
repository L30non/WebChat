package com.leon.webchatbackend.Service;

import com.leon.webchatbackend.Model.ChatParticipant;
import com.leon.webchatbackend.Model.ChatRoom;
import com.leon.webchatbackend.Model.User;
import com.leon.webchatbackend.Repository.ChatParticipantRepository;
import com.leon.webchatbackend.Repository.ChatRoomRepository;
import com.leon.webchatbackend.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ChatParticipantService {

    @Autowired
    private ChatParticipantRepository chatParticipantRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private ChatRoomRepository chatRoomRepository;

    public List<ChatParticipant> getParticipantsByRoomId(Long roomId) {
        return chatParticipantRepository.findByChatRoomId(roomId);
    }

    public List<ChatParticipant> getParticipantsByUserId(Long userId) {
        return chatParticipantRepository.findByUserId(userId);
    }

    public ChatParticipant addParticipantToRoom(Long userId, Long roomId) {
        // Check if user and room exist
        Optional<User> user = userRepository.findById(userId);
        Optional<ChatRoom> room = chatRoomRepository.findById(roomId);
        
        if (user.isEmpty() || room.isEmpty()) {
            throw new RuntimeException("User or Room not found");
        }
        
        // Check if participant already exists
        if (chatParticipantRepository.existsByUserIdAndChatRoomId(userId, roomId)) {
            throw new RuntimeException("User is already a participant of this room");
        }
        
        // Create new participant
        ChatParticipant participant = new ChatParticipant();
        participant.setUser(user.get());
        participant.setChatRoom(room.get());
        participant.setJoinedAt(LocalDateTime.now());
        
        return chatParticipantRepository.save(participant);
    }

    public void removeParticipantFromRoom(Long userId, Long roomId) {
        // Check if participant exists
        if (!chatParticipantRepository.existsByUserIdAndChatRoomId(userId, roomId)) {
            throw new RuntimeException("User is not a participant of this room");
        }
        
        // Find and delete the participant
        List<ChatParticipant> participants = chatParticipantRepository.findByUserIdAndChatRoomId(userId, roomId);
        if (!participants.isEmpty()) {
            chatParticipantRepository.delete(participants.get(0));
        }
    }
}