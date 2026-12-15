package loopings2;

import java.util.Scanner;

public class Tabuada {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1. Tabuada usando while
        System.out.print("Digite um número para ver a tabuada: ");
        int numero = input.nextInt();

        int contador = 1;
        while (contador <= 10) {
            System.out.println(numero + " x " + contador + " = " + (numero * contador));
            contador++;
        }

        // limpar buffer do scanner
        input.nextLine();
        
        // 2. Menu usando do-while
        String opcao;
        do {
            System.out.println("\n1 - Continuar");
            System.out.println("2 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = input.nextLine();

            if (opcao.equals("1")) {
                System.out.print("Digite uma palavra ou frase: ");
                String frase = input.nextLine();
                System.out.println("Você digitou: " + frase);
            } else if (opcao.equals("2")) {
                System.out.println("Obrigado por utilizar o nosso sistema, espero que tenha gostado.");
            }
        } while (!opcao.equals("2"));

        input.close();
    }
}
