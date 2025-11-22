package Velha.example.Jogo.controller; // Corrigido para Velha.example.Jogo

import Velha.example.Jogo.service.JogadorService; // Import corrigido
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RankingController {

    private final JogadorService jogadorService;

    public RankingController(JogadorService jogadorService) {
        this.jogadorService = jogadorService;
    }

    @GetMapping("/ranking")
    public String ranking(Model model) {
        // Busca todos os jogadores e manda para o HTML
        model.addAttribute("players", jogadorService.all());
        return "ranking";
    }
}