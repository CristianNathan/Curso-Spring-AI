package br.com.erudio.service;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ReceitaService {
    private final ChatModel chatModel;
    public ReceitaService(ChatModel chatModel) {
        this.chatModel = chatModel;
    }
    public String criarReceita (String ingredientes, String culinaria, String restricaoDieta){
        var template= """
                Quero criar uma receita usando os seguintes ingredientes: {ingredientes}.
                O tipo de culinária que prefiro é a {culinaria}.
                Por favor, considere as seguintes restrições alimentares: {restricaoDieta}.
                Por favor, forneça uma receita detalhada incluindo título, lista de ingredientes e instruções de preparo
                
                """;
        PromptTemplate promptTemplate = new PromptTemplate(template);
        Map<String, Object> params = Map.of(
                "ingredientes",ingredientes,
                "culinaria",culinaria,
                "restricaoDieta",restricaoDieta
                );
            Prompt prompt = promptTemplate.create(params);
        return chatModel.call(prompt).getResult().getOutput().getText();
    }
}
