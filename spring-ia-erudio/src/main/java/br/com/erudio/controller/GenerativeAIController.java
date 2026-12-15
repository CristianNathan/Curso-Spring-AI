package br.com.erudio.controller;

import br.com.erudio.service.ChatService;
import br.com.erudio.service.ImageService;
import br.com.erudio.service.ReceitaService;
import org.springframework.ai.image.ImageResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class GenerativeAIController {
    private final ChatService chatService;
    private final ReceitaService receitaService;
    private final ImageService imageService;

    public GenerativeAIController(ChatService chatService, ReceitaService receitaService, ImageService imageService) {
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

    return receitaService.criarReceita(ingredientes,culinaria,restricaoDieta);
    }
    @GetMapping("gerador-imagem")
    public List<String> geradorImagem(@RequestParam String prompt,
                              @RequestParam(defaultValue = "hd")String quality,
                              @RequestParam(defaultValue = "1")Integer n,
                              @RequestParam(defaultValue = "1024")Integer height,
                              @RequestParam(defaultValue = "1024")Integer width) {

        ImageResponse response = imageService.generateImage(prompt,quality,n,height,width);
        List<String> imageUrls = response.getResults().stream()
                .map(result -> result.getOutput().getUrl())
                .toList();
        return imageUrls;
    }
}
