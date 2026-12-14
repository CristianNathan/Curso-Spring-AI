package br.com.erudio.controller;

import br.com.erudio.service.ChatService;
import br.com.erudio.service.ReceitaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GenerativeAIController {
    private final ChatService chatService;
    private final ReceitaService receitaService;

    public GenerativeAIController(ChatService chatService, ReceitaService receitaService) {
        this.chatService = chatService;
        this.receitaService = receitaService;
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
}
