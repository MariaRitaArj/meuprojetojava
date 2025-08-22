package aula1508teste;

import aula2208encapsulamento.Pessoa;

    // shift + alt + o para importar, e também apagar 
     //os imports não usados automaticamente

public class Teste {
    public static void main(String[] args) {
        Pessoa p = new Pessoa();
        p.setIdade(8);
        p.setNome("Gato José");

        System.out.println("Nome: " + p.getNome() );
        System.out.println("Idade: " + p.getIdade() );
    }
}
