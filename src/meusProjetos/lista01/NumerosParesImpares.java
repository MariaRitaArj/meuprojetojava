package meusProjetos.lista01;
import java.util.Scanner;

public class NumerosParesImpares {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int somaPares = 0, somaImpares = 0;
        int qtdPares = 0, qtdImpares = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Digite o " + i + "º número: ");
            int num = entrada.nextInt();

            if (num % 2 == 0) {
                somaPares += num;
                qtdPares++;
            } else {
                somaImpares += num;
                qtdImpares++;
            }
        }

        System.out.println("Quantidade Pares: " + qtdPares);
        System.out.println("Soma Pares: " + somaPares);
        System.out.println("Quantidade Ímpares: " + qtdImpares);
        System.out.println("Soma Ímpares: " + somaImpares);
    }
}