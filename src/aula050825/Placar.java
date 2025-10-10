package aula050825;

import java.util.UUID;

public class Placar {
    public Placar(UUID id, int golsMandante, int golsVisitante) {
        this.id = id;
        this.golsMandante = golsMandante;
        this.golsVisitante = golsVisitante;
    }

    private UUID id;
    private int golsMandante;
    private int golsVisitante;

    public Placar() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public int getGolsMandante() {
        return golsMandante;
    }

    public void setGolsMandante(int golsMandante) {
        this.golsMandante = golsMandante;
    }

    public int getGolsVisitante() {
        return golsVisitante;
    }

    public void setGolsVisitante(int golsVisitante) {
        this.golsVisitante = golsVisitante;
    }

}
