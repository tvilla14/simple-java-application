package com.example.messageboard;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class MessageControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private MessageRepository messageRepository;

    @BeforeEach
    void clearMessages() {
        messageRepository.deleteAll();
    }

    @Test
    void displaysMessageBoard() throws Exception {
        messageRepository.save(new Message("Grace", "Welcome!"));

        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Grace")))
                .andExpect(content().string(containsString("Welcome!")));
    }

    @Test
    void createsMessageAndRedirects() throws Exception {
        mockMvc.perform(post("/messages")
                        .param("author", "Lin")
                        .param("content", "First post"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        assertThat(messageRepository.findAll())
                .anySatisfy(message -> {
                    assertThat(message.getAuthor()).isEqualTo("Lin");
                    assertThat(message.getContent()).isEqualTo("First post");
                });
    }

    @Test
    void deletesMessageAndRedirects() throws Exception {
        Message saved = messageRepository.save(new Message("Lin", "Remove me"));

        mockMvc.perform(post("/messages/{id}/delete", saved.getId()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));

        assertThat(messageRepository.existsById(saved.getId())).isFalse();
    }
}
