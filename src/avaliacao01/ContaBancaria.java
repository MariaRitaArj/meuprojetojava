package avaliacao01;

import java.util.List;

public class ContaBancaria {
    int id;
    String titular;
    String numero;
    String agencia;
    double saldo;
    double limite;
    String tipo;
    List<Transacao> transacoes;

    public ContaBancaria() {}

    public ContaBancaria(int id, String titular, String numero, String agencia,
                         double saldo, double limite, String tipo, List<Transacao> transacoes) {
        this.id = id;
        this.titular = titular;
        this.numero = numero;
        this.agencia = agencia;
        this.saldo = saldo;
        this.limite = limite;
        this.tipo = tipo;
        this.transacoes = transacoes;
    }

    public void imprimirRelatorio() {
        System.out.println("* RELATÓRIO DA CONTA BANCÁRIA *");
        System.out.println("Titular: " + titular);
        System.out.println("Número: " + numero);
        System.out.println("Agência: " + agencia);
        System.out.println("Tipo: " + tipo);
        System.out.println("Saldo: R$ " + saldo);
        System.out.println("Limite: R$ " + limite);
        System.out.println("\n* TRANSAÇÕES *");
        for (Transacao t : transacoes) {
            System.out.println("ID: " + t.id + " | Tipo: " + t.tipo + " | Valor: R$ " + t.valor + " | Data: " + t.dataHora + " | Status: " + t.status);
        }
    }
}