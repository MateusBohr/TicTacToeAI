package Velha.example.Jogo.service;

import Velha.example.Jogo.model.Jogador;
import Velha.example.Jogo.repository.JogadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JogadorService {

    private final JogadorRepository repo;

    // O nome do construtor DEVE ser igual ao da classe
    public JogadorService(JogadorRepository repo) {
        this.repo = repo;
    }

    public Jogador findOrCreate(String nome) {
        return repo.findByNome(nome)
                .orElseGet(() -> repo.save(new Jogador(nome)));
    }

    public List<Jogador> all() {
        return repo.findAll();
    }

    public void recordVictory(String nomeVencedor, String nomePerdedor) {
        Jogador v = findOrCreate(nomeVencedor);
        Jogador p = findOrCreate(nomePerdedor);

        v.addVitoria();
        p.addDerrota();

        repo.save(v);
        repo.save(p);
    }

    public void recordDraw(String nome1, String nome2) {
        Jogador p1 = findOrCreate(nome1);
        Jogador p2 = findOrCreate(nome2);

        p1.addEmpate();
        p2.addEmpate();

        repo.save(p1);
        repo.save(p2);
    }
}