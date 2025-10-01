package fila_array;

import java.util.Scanner;

class FilaLinearArrayInterativa {

    private int maxSize;
    private String[] queueArray;
    private int front;
    private int rear;
    private int nItems;

    public FilaLinearArrayInterativa(int size) {
        this.maxSize = size;
        this.queueArray = new String[maxSize];
        this.front = 0;
        this.rear = -1;
        this.nItems = 0;
    }

    public boolean enqueue(String j) {

        if (rear == maxSize - 1) {
            return false;
        }
        queueArray[++rear] = j;
        nItems++;
        return true;
    }

    public String dequeue() {
        if (isEmpty()) {
            return null; // 
        }
        String valor = queueArray[front++];
        nItems--;
        return valor;

    }

    public String peek() {
        if (isEmpty()) {
            return null;
        }
        return queueArray[front];
    }

    public boolean isEmpty() {
        return (nItems == 0);
    }

    public boolean isFull() {
        return (rear == maxSize - 1);
    }

    public String toString() {
        if (isEmpty()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder("[");

        for (int i = front; i <= rear; i++) {
            sb.append(queueArray[i]);
            if (i < rear) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- Gerenciador de Fila Normal (Linear) com Array ---");
        System.out.print("Defina o tamanho máximo da fila: ");
        int size = Integer.parseInt(scanner.nextLine());

        FilaLinearArrayInterativa fila = new FilaLinearArrayInterativa(size);
        int opcao;

        do {
            System.out.println("\n-------------------------------------");
            System.out.println("Fila (Itens: " + fila.nItems + " | Front: " + fila.front + " | Rear: " + fila.rear + "): " + fila.toString());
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
                    if (fila.isFull()) {
                        System.out.println(" Erro: Fila cheia. O 'rear' está no final do Array (" + fila.rear + ").");
                    } else {
                        System.out.print("Digite o elemento para adicionar: ");
                        String elementoEnqueue = scanner.nextLine();
                        fila.enqueue(elementoEnqueue);
                        System.out.println(elementoEnqueue + " adicionado ao fim da fila.");
                    }
                    break;

                case 2:
                    String elementoDequeue = fila.dequeue();
                    if (elementoDequeue != null) {
                        System.out.println(" Elemento removido do início (Dequeue): " + elementoDequeue);
                        System.out.println(" Nota: O espaço na posição " + (fila.front - 1) + " não pode mais ser reutilizado.");
                    } else {
                        System.out.println("Erro: A fila está vazia.");
                    }
                    break;

                case 3:
                    String elementoPeek = fila.peek();
                    if (elementoPeek != null) {
                        System.out.println("Próximo na fila (Peek): " + elementoPeek);
                    } else {
                        System.out.println("Erro: A fila está vazia.");
                    }
                    break;

                case 0:
                    System.out.println("Encerrando o gerenciador de Fila Linear.");
                    break;

                default:
                    System.out.println("?? Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);

        scanner.close();
    }
}
