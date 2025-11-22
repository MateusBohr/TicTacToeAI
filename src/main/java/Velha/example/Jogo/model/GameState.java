package Velha.example.Jogo.model;

import java.util.Arrays;

public class GameState { // Nome ajustado para bater com o Controller

    private String[][] tabuleiro = new String[3][3];
    private int jogador = 0; // 0 = O, 1 = X
    private int jogadasFeitas = 0; // Renomeei 'cont' para ficar mais claro
    private boolean partidaAtiva = true;
    private String vencedor = null; // "O", "X" ou "Empate"

    public GameState() {
        reiniciar(); // Usa o método reiniciar para inicializar
    }

    private String jogadorDaVez() {
        return jogador == 0 ? "X" : "O";
    }

    // Getters
    public String[][] getTabuleiro() { return tabuleiro; }
    public boolean isPartidaAtiva() { return partidaAtiva; }
    public String getVencedor() { return vencedor; }
    public String getJogadorAtual() { return jogadorDaVez(); }

    // Mudei de void para boolean para o Controller saber se funcionou
    public boolean jogar(int linha, int coluna) {
        // Validações
        if (!partidaAtiva) return false;
        if (linha < 0 || linha > 2 || coluna < 0 || coluna > 2) return false;
        if (!tabuleiro[linha][coluna].equals(" ")) return false; // Célula já ocupada

        // Aplica a jogada
        tabuleiro[linha][coluna] = jogadorDaVez();
        jogadasFeitas++;

        verificarPartida();

        // Troca o jogador se a partida ainda estiver rolando
        if (partidaAtiva) {
            jogador = (jogador == 0 ? 1 : 0);
        }

        return true; // Jogada realizada com sucesso
    }

    private void verificarPartida() {
        // 1. Verifica Linhas
        for (int i = 0; i < 3; i++) {
            if (!tabuleiro[i][0].equals(" ") &&
                    tabuleiro[i][0].equals(tabuleiro[i][1]) &&
                    tabuleiro[i][0].equals(tabuleiro[i][2])) {
                finalizar(tabuleiro[i][0]);
                return;
            }
        }

        // 2. Verifica Colunas
        for (int i = 0; i < 3; i++) {
            if (!tabuleiro[0][i].equals(" ") &&
                    tabuleiro[0][i].equals(tabuleiro[1][i]) &&
                    tabuleiro[0][i].equals(tabuleiro[2][i])) {
                finalizar(tabuleiro[0][i]);
                return;
            }
        }

        // 3. Verifica Diagonais
        if (!tabuleiro[1][1].equals(" ")) {
            // Principal
            if (tabuleiro[0][0].equals(tabuleiro[1][1]) && tabuleiro[0][0].equals(tabuleiro[2][2])) {
                finalizar(tabuleiro[1][1]);
                return;
            }
            // Secundária
            if (tabuleiro[0][2].equals(tabuleiro[1][1]) && tabuleiro[0][2].equals(tabuleiro[2][0])) {
                finalizar(tabuleiro[1][1]);
                return;
            }
        }

        // 4. Verifica Empate (Velha)
        // Só é empate se ninguém ganhou e o tabuleiro encheu (9 jogadas)
        if (partidaAtiva && jogadasFeitas == 9) {
            this.vencedor = "Empate";
            this.partidaAtiva = false;
        }
    }

    private void finalizar(String vencedorJogada) {
        this.vencedor = vencedorJogada;
        this.partidaAtiva = false;
    }

    public void reiniciar() {
        for (int i = 0; i < 3; i++) Arrays.fill(tabuleiro[i], " ");
        jogador = 0; // Começa sempre com O (ou aleatório se preferir)
        jogadasFeitas = 0;
        partidaAtiva = true;
        vencedor = null;
    }

    // Formatado para facilitar a leitura da IA
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Tabuleiro atual:\n");
        for (int i = 0; i < 3; i++) {
            sb.append("| ");
            for (int j = 0; j < 3; j++) {
                String valor = tabuleiro[i][j].equals(" ") ? "-" : tabuleiro[i][j];
                sb.append(valor).append(" | ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}