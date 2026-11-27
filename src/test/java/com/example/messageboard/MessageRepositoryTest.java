package com.example.messageboard;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

@DataJpaTest
class MessageRepositoryTest {

    @Autowired
    private MessageRepository messageRepository;

    @Test
    void createsReadsAndDeletesMessage() {
        Message saved = messageRepository.save(new Message("Ada", "Hello, board!"));

        assertThat(saved.getId()).isNotNull();
        assertThat(messageRepository.findById(saved.getId()))
                .get()
                .extracting(Message::getAuthor, Message::getContent)
                .containsExactly("Ada", "Hello, board!");

        messageRepository.deleteById(saved.getId());

        assertThat(messageRepository.findById(saved.getId())).isEmpty();
    }
}
