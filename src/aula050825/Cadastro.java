package aula050825;

import java.util.ArrayList;
import java.util.UUID;

public class Cadastro {
    public static void main(String[] args) {
        Jogador jogador1 = new Jogador();
        jogador1.setId(UUID.randomUUID());
        jogador1.setCpf("222.333.444-55");
        jogador1.setNome("Coutinho");
        jogador1.setNumero("10");
        jogador1.setPosicao("Meia");

        Jogador jogador2 = new Jogador();
        jogador2.setId(UUID.randomUUID());
        jogador2.setCpf("111.222.333-44");
        jogador2.setNome("Mohamed Salah");
        jogador2.setNumero("11");
        jogador2.setPosicao("Atacante");

        ArrayList<Jogador> listaDeJogadores = new ArrayList<>();
        listaDeJogadores.add(jogador1);

        ArrayList<Jogador> listaDeJogadores2 = new ArrayList<>();
        listaDeJogadores2.add(jogador2);

        Time timeMandante = new Time ();
        timeMandante.setId(UUID.randomUUID());
        timeMandante.setNome("Vasco");
        timeMandante.setJogadores(listaDeJogadores);

        Time timeVisitante = new Time ();
        timeVisitante.setId(UUID.randomUUID());
        timeVisitante.setNome("Liverpool");
        timeVisitante.setJogadores(listaDeJogadores2);

        Arbitro arbitro = new Arbitro();
        arbitro.setId(UUID.randomUUID());
        arbitro.setNome("Daronco");
        arbitro.setFifa(false);
        arbitro.setCodigo("123456789");

        Estadio estadio = new Estadio();
        estadio.setId(UUID.randomUUID());
        estadio.setNome("Anfield");


        System.out.println("ID Jogador: " + jogador1.getId());


    }
}
