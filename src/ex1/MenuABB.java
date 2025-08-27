package ex1;

import Abb.ABBint;

import java.util.Scanner;

public class MenuABB {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ABBint abb = new ABBint();
        int opcao;

        do {
            System.out.println("0 - sair");
            System.out.println("1 - Inserir um valor na ABB");
            System.out.println("2 - Apresenta ABB (Em ordem)");
            System.out.println("Opção: ");
            opcao = teclado.nextInt();

            switch (opcao) {
                case 0:
                    System.out.println("Fechando execução.");
                    break;
                case 1:
                    System.out.println("Valor a ser inserido: ");
                    int valor = teclado.nextInt();
                    abb.root = abb.inserir(abb.root, valor);
                    break;
                case 2:
                    System.out.println("\t Apresentação da ABB");
                    abb.show(abb.root);
                    System.out.println();
                    break;
                default:
                    System.out.println("Opção invalida;");
            }
        } while (opcao != 0);

        teclado.close();

    }
}
