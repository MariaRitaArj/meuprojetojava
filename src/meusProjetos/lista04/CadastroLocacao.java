package meusProjetos.lista04;

import java.util.ArrayList;
import java.util.List;

public class CadastroLocacao {
    public static void main(String[] args) {
        Veiculo veic1 = new Veiculo();
        Veiculo veic2 = new Veiculo();
        Veiculo veic3 = new Veiculo();

        veic1.id = 1;
        veic1.modelo = "VW T-Cross";
        veic1.valor = 900.54;

        veic2.id = 2;
        veic2.modelo = "Honda Civic";
        veic2.valor = 1600.98;

        veic3.id = 3;
        veic3.modelo = "Jeep Compass";
        veic3.valor = 1050.55;

        
        List<Veiculo> veiculosLocados = new ArrayList<>();
        veiculosLocados.add(veic1);
        veiculosLocados.add(veic2);
        veiculosLocados.add(veic3);

        
        Locacao locacao = new Locacao();
        locacao.id = 1;
        locacao.status = "Ativo";
        locacao.qtdDiarias = 8;
        locacao.valorDesconto = 200.56;
        locacao.valorTotal = 3552.00;
        locacao.veiculosLocados = veiculosLocados;

        // Impressão estilo cupom fiscal
        System.out.println("*** NOTA FISCAL ***");
        System.out.println("ID: " + locacao.id);
        System.out.println("Status: " + locacao.status);
        System.out.println("Diárias: " + locacao.qtdDiarias);
        System.out.println("Desconto: R$ " + locacao.valorDesconto);
        System.out.println("Valor Total: R$ " + locacao.valorTotal);
        System.out.println("\n*** Veículos Locados ***");

        for (Veiculo v : locacao.veiculosLocados) {
            System.out.println("ID: " + v.id);
            System.out.println("Modelo: " + v.modelo);
            System.out.println("Valor: R$ " + v.valor);
            System.out.println();
        }
    }
}