package pilha_array;

import java.util.Scanner;

class PilhaArrayInterativa {

    private int maxSize;
    private String[] stackArray;
    private int top;

    public PilhaArrayInterativa(int size) {
        this.maxSize = size;
        this.stackArray = new String[maxSize];
        this.top = -1;
    }

    public boolean push(String j) {
        if (isFull()) {
            return false;
        }
        stackArray[++top] = j;
        return true;
    }

    public String pop() {
        if (isEmpty()) {
            return null;
        }
        return stackArray[top--];
    }

    public String peek() {
        if (isEmpty()) {
            return null;
        }
        return stackArray[top];
    }

    public boolean isEmpty() {
        return (top == -1);
    }

    public boolean isFull() {
        return (top == maxSize - 1);
    }

    public String toString() {
        if (isEmpty()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i <= top; i++) {
            sb.append(stackArray[i]);
            if (i < top) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- Gerenciador de Pilha com Array ---");
        System.out.print("Defina o tamanho máximo da pilha: ");
        int size = Integer.parseInt(scanner.nextLine());

        PilhaArrayInterativa pilha = new PilhaArrayInterativa(size);
        int opcao;

        do {
            System.out.println("\n-------------------------------------");
            System.out.println("Pilha (Tamanho: " + (pilha.top + 1) + "/" + pilha.maxSize + "): " + pilha.toString());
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
                    if (pilha.isFull()) {
                        System.out.println("? Erro: Pilha cheia. Capacidade máxima atingida.");
                    } else {
                        System.out.print("Digite o elemento para adicionar: ");
                        String elementoPush = scanner.nextLine();
                        pilha.push(elementoPush);
                        System.out.println("? " + elementoPush + " adicionado ao topo.");
                    }
                    break;

                case 2:
                    String elementoPop = pilha.pop();
                    if (elementoPop != null) {
                        System.out.println("?? Elemento removido do topo (Pop): " + elementoPop);
                    } else {
                        System.out.println("? Erro: A pilha está vazia. Não é possível remover.");
                    }
                    break;

                case 3:
                    String elementoPeek = pilha.peek();
                    if (elementoPeek != null) {
                        System.out.println("? Elemento no topo (Peek): " + elementoPeek);
                    } else {
                        System.out.println("? Erro: A pilha está vazia.");
                    }
                    break;

                case 0:
                    System.out.println("Encerrando o gerenciador de Pilha.");
                    break;

                default:
                    System.out.println("?? Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);

        scanner.close();
    }
}
