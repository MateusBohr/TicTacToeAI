package Velha.example.Jogo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "Jogadores")
public class Jogador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, unique=true)
    private String nome;

    private int vitorias = 0;
    private int empates = 0;
    private int derrotas = 0;

    // Construtor padrão obrigatório para o JPA
    public Jogador() {}

    public Jogador(String nome) {
        this.nome = nome;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public int getVitorias() { return vitorias; }
    public void setVitorias(int vitorias) { this.vitorias = vitorias; }

    public int getEmpates() { return empates; }
    public void setEmpates(int empates) { this.empates = empates; }

    public int getDerrotas() { return derrotas; }
    public void setDerrotas(int derrotas) { this.derrotas = derrotas; }

    // Métodos utilitários
    public void addVitoria() { this.vitorias++; }
    public void addEmpate() { this.empates++; }
    public void addDerrota() { this.derrotas++; }
}