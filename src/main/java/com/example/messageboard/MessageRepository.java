package com.example.messageboard;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Persistence operations for messages.
 */
public interface MessageRepository extends JpaRepository<Message, Long> {
}
