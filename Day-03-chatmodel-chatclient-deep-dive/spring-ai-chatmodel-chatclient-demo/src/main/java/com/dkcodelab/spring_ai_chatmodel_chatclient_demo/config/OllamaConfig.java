package com.dkcodelab.spring_ai_chatmodel_chatclient_demo.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.ollama.api.OllamaApi;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OllamaConfig {

    @Bean
    public OllamaApi ollamaApi() {
        return OllamaApi.builder()
                .baseUrl("http://localhost:11434/")
                .build();
    }

     private OllamaChatOptions ollamaChatOptions = OllamaChatOptions.builder()
            .model("llama3.2")
                        .temperature(0.5) //control the model response - predictive (proper response with factual info) - higher means creative - halluciate will happen
                        .frequencyPenalty(0.5) // reduce the repetition of words  example: java is platform , java is object orient ...
                        .presencePenalty(0.5) //diverse the topic - instead of staying on the same topic give more vocabulary
                        .build();

    @Bean
    public ChatModel chatModel() {

        return OllamaChatModel.builder()
                .ollamaApi(ollamaApi())
                .defaultOptions(ollamaChatOptions)
                .build();
    }

    @Bean
    public ChatClient chatClient() {
        return ChatClient.builder(chatModel())
                .defaultOptions(ollamaChatOptions)
                .defaultSystem("You are a java architect, answer the questions with example")
                .build();
    }

}
