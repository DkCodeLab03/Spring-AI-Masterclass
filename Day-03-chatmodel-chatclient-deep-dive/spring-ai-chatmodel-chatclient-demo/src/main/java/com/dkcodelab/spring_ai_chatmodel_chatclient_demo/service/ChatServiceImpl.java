package com.dkcodelab.spring_ai_chatmodel_chatclient_demo.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.model.Generation;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.ollama.api.OllamaApi;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatServiceImpl implements ChatService {


    private final OllamaApi ollamaApi;

    private final ChatModel chatModel;

    private final ChatClient chatClient;

    public ChatServiceImpl(OllamaApi ollamaApi,ChatModel chatModel,ChatClient chatClient) {
        this.ollamaApi=ollamaApi;
        this.chatModel=chatModel;
        this.chatClient=chatClient;
    }

    @Override
    public String chat(String message) {

        OllamaApi.Message userMessage = OllamaApi.Message.builder(OllamaApi.Message.Role.USER).content(message).build();
        OllamaApi.Message systemMessage = OllamaApi.Message.builder(OllamaApi.Message.Role.SYSTEM).content("You are a java expert so answer all the questions with examples").build();

        OllamaApi.ChatRequest aiChatRequest = OllamaApi.ChatRequest.builder("llama3.2")
                .messages(List.of(userMessage, systemMessage))
                .build();

        OllamaApi.ChatResponse aiChatResponse = ollamaApi.chat(aiChatRequest);

        String content = aiChatResponse.message().content();

        return content;

    }

    @Override
    public String chatWithChatModel(String message) {

        ChatOptions options = ChatOptions.builder()
                .model("llama3.2")
                .temperature(0.2)
                .frequencyPenalty(0.6)
                .presencePenalty(0.6)
                .maxTokens(50) // it will control how many tokens we can use to generate the response
                .build();

        List<Message> messages = List.of( new UserMessage(message),
                new SystemMessage("You are a java expert so answer all the questions with examples"));

        Prompt prompt = new Prompt(
       messages,options
        );

        ChatResponse aiChatModelResponse = chatModel.call(prompt);

        Generation result = aiChatModelResponse.getResult();

        AssistantMessage output = result.getOutput();

        String text = output.getText();

        return text;

    }

    @Override
    public String chatWithChatClient(String message) {

       ChatResponse chatResponse = chatClient.prompt()
                .user(message)
                .call()
                .chatResponse();


        Generation result = chatResponse.getResult();

        AssistantMessage output = result.getOutput();

        String text = output.getText();

        return text;


    }
}
