package com.leon.webchatbackend.Service;

import com.leon.webchatbackend.Model.ChatRoom;
import com.leon.webchatbackend.Repository.ChatRoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ChatRoomService {

    @Autowired
    private ChatRoomRepository chatRoomRepository;

    public List<ChatRoom> getAllChatRooms() {
        return chatRoomRepository.findAll();
    }

    public Optional<ChatRoom> getChatRoomById(Long id) {
        return chatRoomRepository.findById(id);
    }

    public ChatRoom createChatRoom(String name) {
        // Check if chat room name already exists
        if (chatRoomRepository.findByName(name).isPresent()) {
            throw new RuntimeException("Chat room with this name already exists");
        }
        
        // Create new chat room
        ChatRoom chatRoom = new ChatRoom();
        chatRoom.setName(name);
        chatRoom.setCreatedAt(LocalDateTime.now());
        
        return chatRoomRepository.save(chatRoom);
    }

    public ChatRoom updateChatRoom(Long id, String name) {
        Optional<ChatRoom> existingChatRoom = chatRoomRepository.findById(id);
        if (existingChatRoom.isEmpty()) {
            throw new RuntimeException("Chat room not found");
        }
        
        // Check if name already exists (excluding current chat room)
        ChatRoom chatRoom = existingChatRoom.get();
        if (!chatRoom.getName().equals(name) && chatRoomRepository.findByName(name).isPresent()) {
            throw new RuntimeException("Chat room with this name already exists");
        }
        
        chatRoom.setName(name);
        
        return chatRoomRepository.save(chatRoom);
    }

    public void deleteChatRoom(Long id) {
        if (!chatRoomRepository.existsById(id)) {
            throw new RuntimeException("Chat room not found");
        }
        chatRoomRepository.deleteById(id);
    }
    
    public Optional<ChatRoom> findByName(String name) {
        return chatRoomRepository.findByName(name);
    }
}