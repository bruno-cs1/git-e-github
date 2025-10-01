
import java.util.Scanner;

 
public class FilaCircularArray {

    private int maxSize;
    private String[] queueArray;
    private int front; 
    private int rear;   
    private int nItems; 

  
    public FilaCircularArray(int size) {
        this.maxSize = size;
        this.queueArray = new String[maxSize];
        this.front = 0;
        this.rear = -1;
        this.nItems = 0;
    }

   
    
    public boolean enqueue(String j) {
        if (isFull()) {
            return false;
        }
       
        rear = (rear + 1) % maxSize;

      
        queueArray[rear] = j;
        nItems++;
        return true;
    }

   
    public String dequeue() {
        if (isEmpty()) {
            return null;
        }
        String valor = queueArray[front];

        front = (front + 1) % maxSize;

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
        return (nItems == maxSize);
    }

       @Override
    public String toString() {
        if (isEmpty()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder("[");
        int count = 0;
        int current = front;

       
        while (count < nItems) {
            sb.append(queueArray[current]);
            if (count < nItems - 1) {
                sb.append(", ");
            }
                       current = (current + 1) % maxSize;
            count++;
        }
        sb.append("]");
        return sb.toString();
    }

    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- Gerenciador de Fila CIRCULAR com Array ---");
        System.out.print("Defina o tamanho máximo da fila: ");
        int size;
        try {
            size = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Tamanho inválido. Usando tamanho padrão: 5.");
            size = 5;
        }

        FilaCircularArray fila = new FilaCircularArray(size);
        int opcao;

        do {
            System.out.println("\n-------------------------------------");
        
            System.out.println("Fila (Itens: " + fila.nItems + "/" + fila.maxSize
                    + " | Front: " + fila.front + " | Rear: " + fila.rear + "): " + fila.toString());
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
                        System.out.println("? Erro: Fila cheia. Capacidade máxima atingida.");
                    } else {
                        System.out.print("Digite o elemento para adicionar: ");
                        String elementoEnqueue = scanner.nextLine();
                        fila.enqueue(elementoEnqueue);
                        System.out.println("? " + elementoEnqueue + " adicionado ao fim da fila (Posição Array: " + fila.rear + ").");
                    }
                    break;

                case 2:
                    String elementoDequeue = fila.dequeue();
                    if (elementoDequeue != null) {
                        System.out.println("?? Elemento removido do início (Dequeue): " + elementoDequeue);
                        System.out.println("? Espaço liberado no Array, permitindo reutilização.");
                    } else {
                        System.out.println("? Erro: A fila está vazia. Não há quem atender.");
                    }
                    break;

                case 3:
                    String elementoPeek = fila.peek();
                    if (elementoPeek != null) {
                        System.out.println("? Próximo na fila (Peek): " + elementoPeek);
                    } else {
                        System.out.println("? Erro: A fila está vazia.");
                    }
                    break;

                case 0:
                    System.out.println("Encerrando o gerenciador de Fila Circular.");
                    break;

                default:
                    System.out.println("?? Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);

        scanner.close();
    }
}
