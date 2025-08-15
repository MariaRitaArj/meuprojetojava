package avaliacao;

import java.time.LocalDateTime;
import java.util.List;

public class Playlist {
    public int id;
    public String titulo;
    public boolean publica;
    public int totalMusicas;
    public int duracaoTotalSeg;
    public LocalDateTime dataCriacao;
    public List<Musica> musicas;

    public Playlist () {

    }
    public Playlist (int id, String titulo, boolean publica, List<Musica> musicas, int totalMusicas, int duracaoTotalSeg, LocalDateTime dataCriacao) {
        this.id = id;
        this.titulo = titulo;
        this.publica = publica;
        this.totalMusicas = totalMusicas;
        this.duracaoTotalSeg = duracaoTotalSeg;
        this.dataCriacao = dataCriacao;
        this.musicas = musicas;
    }
}
