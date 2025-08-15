package avaliacao;

public class Musica {
    int id;
    String titulo;
    String artista;
    int duracaoSeg;
    String genero;

    //construtor vazio
    public Musica () {}

    //construtor cheio
    public Musica(int id, String titulo, String artista, int duracaoSeg, String genero) {
        this.id = id;
    this.titulo = titulo;
    this.artista = artista;
    this.duracaoSeg = duracaoSeg;
    this.genero = genero;
    }
    
}

