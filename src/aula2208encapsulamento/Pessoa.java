package aula2208encapsulamento;

public class Pessoa {
    private String nome;
    private int idade;

    // código boiler plate = repetitivos padrões
    public String getNome() {
         return this.nome;
    }

    public int getIdade() {
         return this.idade;
    }

    // pode fazer esse serviço anterior de forma 
    // automatica, tocando na lâmpada na linha

    // se privar, não vai ter acesso, mesmo no mesmo pacote
    // ctrl + alt + seta pra baixo para escrever em mais de uma linha
    // set = forma de inserir

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        if(idade < 0) {
            System.out.println("Valor inválido! ");
        } else {
            this.idade = idade;
        }
        
        // se usar um return no lugar do else, o algotimo
        // não chega a acessar a ultima parte, caso fique no if
    }



}