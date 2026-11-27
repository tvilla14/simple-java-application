package com.example.messageboard;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Web endpoints for viewing and managing messages.
 */
@Controller
public class MessageController {

    private final MessageRepository messageRepository;

    /**
     * Creates a controller backed by the message repository.
     *
     * @param messageRepository repository for messages
     */
    public MessageController(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    /**
     * Displays all messages, newest first.
     *
     * @param model view model
     * @return the message board view
     */
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("messages",
                messageRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt")));
        return "index";
    }

    /**
     * Saves a message and returns to the message board.
     *
     * @param author message author
     * @param content message text
     * @return redirect to the message board
     */
    @PostMapping("/messages")
    public String createMessage(@RequestParam String author, @RequestParam String content) {
        messageRepository.save(new Message(author, content));
        return "redirect:/";
    }

    /**
     * Deletes a message and returns to the message board.
     *
     * @param id message identifier
     * @return redirect to the message board
     */
    @PostMapping("/messages/{id}/delete")
    public String deleteMessage(@PathVariable Long id) {
        messageRepository.deleteById(id);
        return "redirect:/";
    }
}
