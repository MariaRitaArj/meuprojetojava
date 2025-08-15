package avaliacao;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CadastroApp {
    public static void main(String[] args) {
        Musica msc1 = new Musica(1, "10 Minutos Longe de Voce", "Victor & Leo, Henrique e Juliano", 240, "Sertanejo");

        Musica msc2 = new Musica();
        msc2.id = 2;
        msc2.titulo = "Realidade ou Fantasia";
        msc2.artista = "Henrique e Juliano";
        msc2.duracaoSeg = 182;
        msc2.genero = "Sertanejo";
        
        Musica msc3 = new Musica(3, "Vem Pra Minha Vida", "Henrique e Juliano", 182, "Sertanejo");

        List<Musica> listaMusicas = new ArrayList<> ();
        listaMusicas.add(msc1);
        listaMusicas.add(msc2);
        listaMusicas.add(msc3);

        Playlist playlist = new Playlist(1, "Romanticas de H&J", true, listaMusicas, listaMusicas.size(), 604, LocalDateTime.now());

        System.out.println(" * PLAYLIST *");
        System.out.println("ID: " + playlist.id);
        System.out.println("Nome: " + playlist.titulo);
        System.out.println("Pública: " + playlist.publica);
        System.out.println("Total de Músicas: " + playlist.totalMusicas);
        System.out.println("Duração Total (seg): " + playlist.duracaoTotalSeg);
        System.out.println("Data de Criação: " + playlist.dataCriacao);

        System.out.println("\n * MÚSICAS * ");

        for (Musica msc : playlist.musicas) {
            System.out.println("ID: " + msc.id + "| Título: " + msc.titulo + "| Artista: " + msc.artista + "| Duração: " + msc.duracaoSeg + "seg | Gênero: " + msc.genero);
        }

    }
}
