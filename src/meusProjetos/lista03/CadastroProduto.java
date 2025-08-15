package meusProjetos.lista03;

public class CadastroProduto {
    public static void main(String[] args) {
        //invocando os métodos construtores
        //para criação dos objetos
        Produto produto1 = new Produto();

        produto1.id = 10;
        produto1.nome = "Esmalte Carmim";
        produto1.codigoBarras = "20250001";
        produto1.descricao = "Esmalte vermelho Carmim Risqué";
        produto1.valor = 5.95;

        Produto produto2 = new Produto(11, "Removedor de esmalte", "20250002", "Removedor de esmalte farmax 500mL, sem acetona", 29.50);

        Produto produto3 = new Produto(12, "Base fortalecedora", "20250003", "Base fortalecedora para unhas, Impala", 6.50);

       //imprimir dados
       produto1.imprimirDados (1);
       produto2.imprimirDados (2);
       produto3.imprimirDados (3);


    }
}

    

