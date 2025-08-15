package meusProjetos.lista01;
import java.util.Scanner;

public class CalculadoraIMC {

    public static void main(String[] args) {
        Scanner calculo = new Scanner(System.in);

        System.out.print("Digite seu nome ---> ");
        String nome = calculo.nextLine();

        System.out.print("Digite seu peso (kg) ---> ");
        double peso = calculo.nextDouble();

        System.out.print("Digite sua altura (m) ---> ");
        double altura = calculo.nextDouble();

        double imc = peso / (altura * altura);

        System.out.println(nome + ", seu IMC é ---> " + String.format("%.2f", imc));

        if (imc < 18.5) {
            System.out.println(nome + ", você está abaixo do peso");
        } else if (imc < 25) {
            System.out.println(nome + ", você está com o peso normal");
        } else if (imc < 30) {
            System.out.println(nome + ", você está com sobrepeso");
        } else if (imc <= 34.9) {
            System.out.println(nome + ", você está com obesidade grau I");
        } else if (imc < 40) {
            System.out.println(nome + ", você está com obesidade grau II");
        } else {
            System.out.println(nome + ", você está com obesidade grau III");
        }
    }
}