package aula09;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();
        aluno1.nome = "Maria Rita";
        aluno1.idade = 17;

        Matricula mat = new Matricula();
        mat.status = "Matriculado";
        mat.codigo = "202310070017";
        mat.data = LocalDateTime.now();
        mat.aluno = aluno1;

        System.out.println("Dados Matricula");
        System.out.println("Aluno: " + mat.aluno.nome);
        System.out.println("Idade: " + mat.aluno.idade);
        System.out.println("Matricula: " + mat.codigo);
        System.out.println("Status: " + mat.status);

    }
}
