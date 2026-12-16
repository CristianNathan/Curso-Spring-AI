package br.com.erudio.controller;

import br.com.erudio.service.ChatService;
import br.com.erudio.service.ImageService;
import br.com.erudio.service.ReceitaService;
import org.springframework.ai.image.ImageResponse;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.InputStream;
import java.net.URI;
import java.util.Base64;

@RestController
@RequestMapping("ai")
public class GenerativeAIController {

    private final ChatService chatService;
    private final ReceitaService receitaService;
    private final ImageService imageService;

    public GenerativeAIController(ChatService chatService,
                                  ReceitaService receitaService,
                                  ImageService imageService) {
        this.chatService = chatService;
        this.receitaService = receitaService;
        this.imageService = imageService;
    }

    @GetMapping("ask-ai")
    public String getResponse(@RequestParam String prompt) {
        return chatService.getResponse(prompt);
    }

    @GetMapping("ask-ai-options")
    public String getResponseWithOptions(@RequestParam String prompt) {
        return chatService.getResponseWithOptions(prompt);
    }

    @GetMapping("criar-receita")
    public String criarReceita(@RequestParam String ingredientes,
                               @RequestParam(defaultValue = "sem preferencia de culinaria") String culinaria,
                               @RequestParam(defaultValue = "nenhuma restricao alimentar") String restricaoDieta) {

        return receitaService.criarReceita(ingredientes, culinaria, restricaoDieta);
    }

    @GetMapping(value = "gerador-imagem", produces = MediaType.IMAGE_PNG_VALUE)
    public byte[] geradorImagem(@RequestParam String prompt,
                                @RequestParam(defaultValue = "medium") String quality,
                                @RequestParam(defaultValue = "1") Integer n,
                                @RequestParam(defaultValue = "1024") Integer height,
                                @RequestParam(defaultValue = "1024") Integer width) throws Exception {

        ImageResponse response = imageService.generateImage(prompt, quality, n, height, width);
        var image = response.getResult().getOutput();

        if (image.getB64Json() != null) {
            return Base64.getDecoder().decode(image.getB64Json());
        }

        try (InputStream in = URI.create(image.getUrl()).toURL().openStream()) {
            return in.readAllBytes();
        }
    }
}