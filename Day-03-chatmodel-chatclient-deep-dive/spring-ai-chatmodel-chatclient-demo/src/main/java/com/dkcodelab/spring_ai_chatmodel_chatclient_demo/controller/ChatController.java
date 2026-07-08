package com.dkcodelab.spring_ai_chatmodel_chatclient_demo.controller;

import com.dkcodelab.spring_ai_chatmodel_chatclient_demo.dto.ChatRequest;
import com.dkcodelab.spring_ai_chatmodel_chatclient_demo.service.ChatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping("/chat")
    public ResponseEntity<String> sendMessage(@RequestBody ChatRequest chatRequest) {

        return ResponseEntity.ok(chatService.chat(chatRequest.message()));

    }

    @PostMapping("/chatmodel-chat")
    public ResponseEntity<String> sendMessageUsingChatModel(@RequestBody ChatRequest chatRequest) {

        return ResponseEntity.ok(chatService.chatWithChatModel(chatRequest.message()));

    }

    @PostMapping("/chatclient-chat")
    public ResponseEntity<String> sendMessageUsingChatClient(@RequestBody ChatRequest chatRequest) {

        return ResponseEntity.ok(chatService.chatWithChatClient(chatRequest.message()));

    }

}
