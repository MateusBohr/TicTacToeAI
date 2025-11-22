package Velha.example.Jogo.controller;

import Velha.example.Jogo.model.GameState;
import Velha.example.Jogo.service.JogadorService;

// Imports do LangChain4j (Gemini)
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@RequestMapping("/jogo")
@SessionAttributes({"game", "player1", "player2"})
public class JogoController {

    private final JogadorService jogadorService;

    @Value("${gemini.api.key}")
    private String geminiApiKey;

    public JogoController(JogadorService jogadorService) {
        this.jogadorService = jogadorService;
    }

    @ModelAttribute("game")
    public GameState gameState() {
        return new GameState();
    }

    @GetMapping
    public String jogo(@ModelAttribute("game") GameState game,
                       @RequestParam(required = false) String p1,
                       @RequestParam(required = false) String p2,
                       Model model) {

        if (p1 != null && !p1.isBlank()) model.addAttribute("player1", p1);
        if (p2 != null && !p2.isBlank()) model.addAttribute("player2", p2);

        atualizarModel(model, game); // Método auxiliar para não repetir código

        return "jogo";
    }

    @PostMapping("/jogada")
    public String jogada(@ModelAttribute("game") GameState game,
                         @RequestParam int linha,
                         @RequestParam int coluna,
                         @ModelAttribute("player1") String player1,
                         @ModelAttribute("player2") String player2,
                         Model model) {

        if (game.isPartidaAtiva()) {
            if (game.jogar(linha, coluna)) {
                if (!game.isPartidaAtiva()) {
                    String vencedor = game.getVencedor();
                    if ("Empate".equals(vencedor)) {
                        jogadorService.recordDraw(player1, player2);
                    } else {
                        String nomeVencedor = vencedor.equals("O") ? player1 : player2;
                        String nomePerdedor = vencedor.equals("O") ? player2 : player1;
                        jogadorService.recordVictory(nomeVencedor, nomePerdedor);
                    }
                }
            }
        }
        return "redirect:/jogo";
    }

    @PostMapping("/reiniciar")
    public String reiniciar(SessionStatus status) {
        status.setComplete();
        return "redirect:/jogo";
    }

    @PostMapping("/dica")
    public String dica(@ModelAttribute("game") GameState game, Model model) {
        try {
            // DEBUG: Verificando a chave no console
            System.out.println("=== DEBUG GEMINI ===");
            if (geminiApiKey == null || geminiApiKey.length() < 10) {
                System.out.println("ERRO: Chave inválida ou não lida: " + geminiApiKey);
            } else {
                System.out.println("Chave lida (início): " + geminiApiKey.substring(0, 5) + "...");
            }

            // Configuração da IA com o modelo padrão (sem 'latest' para evitar 404)
            ChatLanguageModel gemini = GoogleAiGeminiChatModel.builder()
                    .apiKey(geminiApiKey.trim())
                    .modelName("gemini-2.5-flash")
                    .temperature(0.7)
                    .build();

            String prompt = "Você é um mestre de Jogo da Velha. Analise o tabuleiro abaixo e dê uma dica curta (máx 2 frases) para o jogador '" + game.getJogadorAtual() + "'. Indique a linha e coluna (0-2) ideal.\n\n"
                    + game.toString();

            String resposta = gemini.generate(prompt);
            model.addAttribute("dica", resposta);

        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("dica", "Erro na IA: " + e.getMessage() + " (Veja o console)");
        }

        atualizarModel(model, game); // Garante que o tabuleiro apareça mesmo com erro
        return "jogo";
    }

    // Método auxiliar para evitar repetição de código e erros de variáveis faltando
    private void atualizarModel(Model model, GameState game) {
        model.addAttribute("tabuleiro", game.getTabuleiro());
        model.addAttribute("vencedor", game.getVencedor());
        model.addAttribute("partidaAtiva", game.isPartidaAtiva());
        model.addAttribute("jogador", game.getJogadorAtual());
    }
}