package com.learning.imagegenproject;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.image.ImageModel;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.ai.openai.OpenAiImageModel;
import org.springframework.ai.openai.OpenAiImageOptions;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ImageGenController {
    private ChatClient chatClient;
    private OpenAiImageModel openAiImageModel;

    public ImageGenController(OpenAiImageModel openAiImageModel, ChatClient.Builder builder){
        this.openAiImageModel = openAiImageModel;
        chatClient = builder.build();
    }

    @PostMapping("/image/{query}")
    public String genImage(@PathVariable String query){
        ImagePrompt prompt = new ImagePrompt(query, OpenAiImageOptions.builder()
                .height(1024)
                .width(1024)
                .quality("hd")
                .style("natural")
                .build()
        );
        ImageResponse response = openAiImageModel.call(prompt);

        return response.getResult().getOutput().getUrl();
    }




}
