
package pilha_e_fila;

import java.util.Scanner;
import java.util.Stack;

public class Pilha_biblioteca {

    public static void main(String[] args) {
      
        Stack<String> pilha = new Stack<>();
        Scanner scanner = new Scanner(System.in);
        int opcao;

        System.out.println("--- Gerenciador de Pilha  ---");

        do {
            System.out.println("\n-------------------------------------");
            System.out.println("Pilha atual: " + pilha);
            System.out.println("Selecione uma opção:");
            System.out.println("1. Adicionar elemento (Push)");
            System.out.println("2. Remover elemento (Pop)");
            System.out.println("3. Visualizar topo (Peek)");
            System.out.println("0. Sair");
            System.out.print("Opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                opcao = -1;
            }

            switch (opcao) {
                case 1:
                    System.out.print("Digite o elemento para adicionar: ");
                    String elementoPush = scanner.nextLine();
                    pilha.push(elementoPush);
                    System.out.println(elementoPush + " adicionado ao topo.");
                    break;

                case 2:
                    if (!pilha.isEmpty()) {
                        String elementoPop = pilha.pop();
                        System.out.println(" Elemento removido do topo : " + elementoPop);
                    } else {
                        System.out.println(" Erro: A pilha está vazia. Não é possível remover.");
                    }
                    break;

                case 3:
                    if (!pilha.isEmpty()) {
                        String elementoPeek = pilha.peek();
                        System.out.println("Elemento no topo (Peek): " + elementoPeek);
                    } else {
                        System.out.println(" Erro: A pilha está vazia.");
                    }
                    break;

                case 0:
                    System.out.println("Encerrando o gerenciador de Pilha. Até mais!");
                    break;

                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);

        scanner.close();
    }
}

