package meusProjetos.lista03;

public class Produto {
    public int id;
    public String nome;
    public String codigoBarras;
    public String descricao;
    public double valor;

    //declarando explicitamente o método construtor vazio
    //além de criar objeto, executa o código contido no bloco
    public Produto() {
       System.out.println("Quem chamou o construtor vazio! ");
    }
    
    public Produto(String nome) {
        this.nome = nome; 
    }

    public Produto(int id, String nome, String codigoBarras, String descricao, double valor) {
        this.id = id;
        this.nome = nome;
        this.codigoBarras = codigoBarras;
        this.descricao = descricao;
        this.valor = valor;
    }


    //assinatura
    //proteção + retorno + nome + parâmetros
    public void imprimirDados() {
        System.out.println("ID: " + id);
        System.out.println("Nome: " + nome);
        System.out.println("Descricao: " + descricao);
        System.out.println("Codigo de barras: " + codigoBarras);
        System.out.println("Valor: " + valor);
    }

    //sobrecarga de métodos = repetição da mesma assinatura
    //mudando somente o parãmetro

    public void imprimirDados(int ordem) {
        System.out.println("Produto: " + ordem);
        System.out.println("ID: " + id);
        System.out.println("Nome: " + nome);
        System.out.println("Descricao: " + descricao);
        System.out.println("Codigo de barras: " + codigoBarras);
        System.out.println("Valor: " + valor);
    }
}