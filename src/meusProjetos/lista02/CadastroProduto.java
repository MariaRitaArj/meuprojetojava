package meusProjetos.lista02;

public class CadastroProduto {
    public static void main(String[] args) {

        Produto p1 = new Produto();
        p1.id = 88;
        p1.nome = "Base Time Wise 3d";
        p1.descricao = "Base da Mary Kay";
        p1.valor = 79.90;

        Produto p2 = new Produto();
        p2.id = 89;
        p2.nome = "Corretivo Natura Una";
        p2.descricao = "Corretivo cobertura extrema 24h";
        p2.valor = 44.93;
        
        Produto p3 = new Produto();
        p3.id = 90;
        p3.nome = "BT Skinpowder";
        p3.descricao = "Pó solto da Bruna Tavares";
        p3.valor = 55.12;

        System.out.println("Produto 1: ");
        System.out.println("ID: "+p1.id);
        System.out.println("Nome: "+p1.nome);
        System.out.println("Descrição: "+p1.descricao);
        System.out.println("Valor: "+p1.valor);

        System.out.println("\nProduto 2: ");
        System.out.println("ID: "+p2.id);
        System.out.println("Nome: "+p2.nome);
        System.out.println("Descrição: "+p2.descricao);
        System.out.println("Valor: "+p2.valor);

        System.out.println("\nProduto 3: ");
        System.out.println("ID: "+p3.id);
        System.out.println("Nome: "+p3.nome);
        System.out.println("Descrição: "+p3.descricao);
        System.out.println("Valor: "+p3.valor);

    }
}
