package br.com.erudio.service;

import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.ai.openai.OpenAiImageModel;
import org.springframework.ai.openai.OpenAiImageOptions;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ImageService {

    private final OpenAiImageModel imageModel;
    private final String model;

    public ImageService(OpenAiImageModel imageModel,
                        @Value("${spring.ai.openai.image.options.model:gpt-image-2}") String model) {
        this.imageModel = imageModel;
        this.model = model;
    }

    public ImageResponse generateImage(String prompt, String quality,
                                       Integer n, Integer height, Integer width) {

        String q = quality == null ? "auto" : quality.toLowerCase();
        q = switch (q) {
            case "hd" -> "high";
            case "standard" -> "medium";
            case "low", "medium", "high", "auto" -> q;
            default -> "auto";
        };

        OpenAiImageOptions options = OpenAiImageOptions.builder()
                .model(model)
                .quality(q)
                .n(n == null ? 1 : n)
                .height(height)
                .width(width)
                .build();

        return imageModel.call(new ImagePrompt(prompt, options));
    }
}