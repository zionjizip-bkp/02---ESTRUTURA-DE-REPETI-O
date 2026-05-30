import java.util.Scanner;

/*
2. Faça um programa que receba a idade de 10 pessoas e que calcule e mostre a
quantidade de pessoas com idade maior ou igual a 18 anos. Obrigatório o uso da
estrutura for.
*/

public class Idades {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int idade;
        int contador = 0;

        for (int i = 1; i <= 10; i++) {

            System.out.print("Digite a idade da pessoa " + i + ": ");
            idade = sc.nextInt();

            if (idade >= 18) {
                contador++;
            }
        }

        System.out.println("Quantidade de pessoas com 18 anos ou mais: " + contador);

        sc.close();
    }
}
