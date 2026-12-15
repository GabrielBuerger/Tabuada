package loopings2;

import java.util.Scanner;

public class tabuada {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Tabuada usando while
        System.out.print("Digite um número para ver a tabuada: ");
        int numero = scanner.nextInt();

        int contador = 1;
        while (contador <= 10) {
            System.out.println(numero + " x " + contador + " = " + (numero * contador));
            contador++;
        }

        // 2. Menu usando do-while
        String opcao;
        do {
            System.out.println("\n1 - Continuar");
            System.out.println("2 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextLine().trim();

            if (opcao.equals("1")) {
                System.out.print("Digite uma palavra ou frase: ");
                String frase = scanner.nextLine();
                System.out.println("Você digitou: " + frase);
            } else if (opcao.equals("2")) {
                System.out.println("Obrigado por utilizar o nosso sistema, espero que tenha gostado.");
            }
        } while (!opcao.equals("2"));

        scanner.close();
    }
}
