package com.example.messageboard;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDateTime;

/**
 * A message posted to the message board.
 */
@Entity
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String author;

    private String content;

    private LocalDateTime createdAt;

    /**
     * Creates an empty message for JPA.
     */
    public Message() {
    }

    /**
     * Creates a message with the given author and content.
     *
     * @param author the message author
     * @param content the message text
     */
    public Message(String author, String content) {
        this.author = author;
        this.content = content;
        this.createdAt = LocalDateTime.now();
    }

    /**
     * Returns the message identifier.
     *
     * @return the identifier
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the message identifier.
     *
     * @param id the identifier
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Returns the author.
     *
     * @return the author
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Sets the author.
     *
     * @param author the author
     */
    public void setAuthor(String author) {
        this.author = author;
    }

    /**
     * Returns the message text.
     *
     * @return the message text
     */
    public String getContent() {
        return content;
    }

    /**
     * Sets the message text.
     *
     * @param content the message text
     */
    public void setContent(String content) {
        this.content = content;
    }

    /**
     * Returns the message creation time.
     *
     * @return the creation time
     */
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    /**
     * Sets the message creation time.
     *
     * @param createdAt the creation time
     */
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
