package aula050825;

import java.util.List;
import java.util.UUID;

public class Time {
    public Time(UUID id, String nome, List<Jogador> jogadores) {
        this.id = id;
        this.nome = nome;
        this.jogadores = jogadores;
    }
    public Time() {
        //TODO Auto-generated constructor stub
    }
    private UUID id;
    private String nome;
    private List<Jogador> jogadores;
    public UUID getId() {
        return id;
    }
    public void setId(UUID id) {
        this.id = id;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public List<Jogador> getJogadores() {
        return jogadores;
    }
    public void setJogadores(List<Jogador> jogadores) {
        this.jogadores = jogadores;
    }


}
