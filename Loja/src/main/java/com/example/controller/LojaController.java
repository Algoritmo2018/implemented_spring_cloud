package com.example.controller;

import java.util.List;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.reactive.function.client.WebClient;

@Controller
public class LojaController {

    private static final ParameterizedTypeReference<List<String>> LISTA_DE_STRINGS =
            new ParameterizedTypeReference<>() {};

    private final WebClient webClient;

    public LojaController(WebClient.Builder loadBalancedWebClientBuilder) {
        this.webClient = loadBalancedWebClientBuilder.build();
    }

    @GetMapping("/")
    public String home(Model model) {
        // Chamada ao microserviço Alpha pelo nome registado no Eureka
        model.addAttribute("produtosAlpha", buscar("http://alpha-service/dispositivos"));
        // Chamada ao microserviço Beta
        model.addAttribute("produtosBeta", buscar("http://beta-service/dispositivos"));
        return "produtos"; // Resolve para /WEB-INF/jsp/produtos.jsp
    }

    private List<String> buscar(String url) {
        return webClient.get()
                .uri(url)
                .retrieve()
                .bodyToMono(LISTA_DE_STRINGS)
                .block(); // Em produção, evite .block() em fluxos reativos
    }
}
