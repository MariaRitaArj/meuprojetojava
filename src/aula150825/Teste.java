package aula150825;

public class Teste {
    public static void main(String[] args) {
        //só posso atribuir valores a atributos
        //quando instancio o objeto
        Pessoa p = new Pessoa();
        Pessoa.nome = "gato josé";

        //com exceção de atributos
        //ou métodos estáticos
        Pessoa.nome = "gato preto";
        
        System.out.println("Nome: " + Pessoa.nome);
        System.out.println("Nome: " + Pessoa.nome);
    }
}
