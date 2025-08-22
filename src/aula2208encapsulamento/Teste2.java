package aula2208encapsulamento;

public class Teste2 {
    public static void main(String[] args) {
        Pessoa p = new Pessoa();
        p.setIdade(10);
        p.setNome("Eliomar Campos");

        System.out.println("Nome: " + p.getNome() );
        System.out.println("Idade: " + p.getIdade() );
    }
}
