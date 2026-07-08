package com.dkcodelab.spring_ai_chatmodel_chatclient_demo.service;

public interface ChatService {

    String chat(String message);

    String chatWithChatModel(String message);

    String chatWithChatClient(String message);
}
