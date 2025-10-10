package aula050825;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class Partida {
    private UUID id;
    private List<Arbitro> arbitros;
    private LocalDateTime data;
    private Time timeMandante;
    private Time timeVisitante;
    private Placar placar;
    private Estadio estadio;
    
    public Partida(UUID id, List<Arbitro> arbitros, LocalDateTime data, Time timeMandante, Time timeVisitante,
            Placar placar, Estadio estadio) {
        this.id = id;
        this.arbitros = arbitros;
        this.data = data;
        this.timeMandante = timeMandante;
        this.timeVisitante = timeVisitante;
        this.placar = placar;
        this.estadio = estadio;
    }

    
}
