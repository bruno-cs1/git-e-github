package Fila_biblioteca;

import java.util.Scanner;
import java.util.Queue;
import java.util.LinkedList;

public class fila_biblioteca {

    public static void main(String[] args) {
        Queue<String> fila = new LinkedList<>();
        Scanner scanner = new Scanner(System.in);
        int opcao;
        System.out.println("--- Gerenciador de Fila  ---");
        do {
            System.out.println("\n-------------------------------------");
            System.out.println("Fila atual: " + fila);
            System.out.println("Selecione uma opção:");
            System.out.println("1. Adicionar elemento (Enqueue)");
            System.out.println("2. Remover elemento (Dequeue)");
            System.out.println("3. Visualizar próximo (Peek)");
            System.out.println("0. Sair");
            System.out.print("Opção: ");
            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                opcao = -1; 
            }
            switch (opcao) {
                case 1:
                    System.out.print("Digite o elemento para adicionar (fim da fila): ");
                    String elementoOffer = scanner.nextLine();
                    fila.offer(elementoOffer);
                    System.out.println(elementoOffer + " adicionado ao fim da fila.");
                    break;

                case 2:
                    if (!fila.isEmpty()) {
                        String elementoPoll = fila.poll(); 
                        System.out.println("?? Elemento removido do início (Dequeue): " + elementoPoll);
                    } else {
                        System.out.println("? Erro: A fila está vazia. Não há quem atender.");
                    }
                    break;

                case 3:
                    if (!fila.isEmpty()) {
                        String elementoPeek = fila.peek();
                        System.out.println(" Próximo na fila (Peek): " + elementoPeek);
                    } else {
                        System.out.println(" Erro: A fila está vazia.");
                    }
                    break;

                case 0:
                    System.out.println("Encerrando o gerenciador de Fila. Até mais!");
                    break;
                default:
                    System.out.println(" Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);
        scanner.close();
    }
}
