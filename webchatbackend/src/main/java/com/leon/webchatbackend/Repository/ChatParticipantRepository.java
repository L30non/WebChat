package com.leon.webchatbackend.Repository;

import com.leon.webchatbackend.Model.ChatParticipant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChatParticipantRepository extends JpaRepository<ChatParticipant, Long> {
    List<ChatParticipant> findByChatRoomId(Long roomId);
    List<ChatParticipant> findByUserId(Long userId);
    boolean existsByUserIdAndChatRoomId(Long userId, Long roomId);
    List<ChatParticipant> findByUserIdAndChatRoomId(Long userId, Long roomId);
}