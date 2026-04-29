package com.teaching_assistant.writing.controller;

import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.input.Prompt;
import dev.langchain4j.model.input.PromptTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class AlphabetController {

    @Autowired
    private final ChatModel chatModel;

    public AlphabetController(ChatModel chatModel){
        this.chatModel = chatModel;
    }

    @GetMapping("/letter-formation")
    public String letterFormation(@RequestParam(value ="alphabet") String alphabet){
        String systemMessage = "You are a teaching assistant. Your task is to help 3-5 year olds with writing. " +
                "When a user enters any alphabet you have to tell them a story for its formation, for example for letter A," +
                "your story will be: A is a tall, pointy mountain!\n" +
                "First, two slanting friends climb up from the ground and meet at the top—like they’re touching heads and saying hello.\n" +
                "Then, a sleepy little bridge comes in the middle and takes a nap between them.\n" +
                "And voilà! The mountain becomes the letter A";
        String userMessageTemplate = String.format("Please share a story for formation of letter %s",alphabet);
        List<ChatMessage> messages = new ArrayList<>();
        SystemMessage systemMessageObj = new SystemMessage(systemMessage);
        messages.add(systemMessageObj);
        UserMessage userMessage = new UserMessage(userMessageTemplate);
        messages.add(userMessage);
        ChatResponse chatResponse = chatModel.chat(messages);
        return chatResponse.aiMessage().text();
    }

}
