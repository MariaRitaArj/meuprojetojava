package avaliacao01;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CadastroApp {
    public static void main(String[] args) {
        
        Transacao trsc1 = new Transacao(1, "Depósito", 5542.47, LocalDateTime.now(), "Finalizada");
        Transacao trsc2 = new Transacao(2, "Saque", 1200.00, LocalDateTime.now(), "Cancelada");
        Transacao trsc3 = new Transacao(3, "Depósito", 15700.00, LocalDateTime.now(), "Finalizada");

        List<Transacao> transacoes = new ArrayList<>();
        transacoes.add(trsc1);
        transacoes.add(trsc2);
        transacoes.add(trsc3);
    }
}
