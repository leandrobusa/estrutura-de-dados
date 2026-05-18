package com.pilha;

public class Main {


    private static final String HEADER =
            String.format("%-12s %-18s %-10s %-10s %-20s",
                    "Operação", "Valor", "Min", "Max", "Pilha (topo→base)");
    private static final String SEPARATOR = "-".repeat(72);

    public static void main(String[] args) {
        MinMaxStack<Integer> pilha = new MinMaxStack<>();

        System.out.println("=== PILHA MÍNIMA E MÁXIMA ===\n");
        System.out.println(HEADER);
        System.out.println(SEPARATOR);

        push(pilha, 5);
        push(pilha, 3);
        push(pilha, 7);
        push(pilha, 3);
        push(pilha, 7);
        push(pilha, 1);
        push(pilha, 10);
        push(pilha, 4);

        System.out.println(SEPARATOR);

        pop(pilha);
        pop(pilha);
        pop(pilha);
        pop(pilha);
        pop(pilha);
        pop(pilha);
        pop(pilha);
        pop(pilha);

        System.out.println(SEPARATOR);
        System.out.println("Pilha vazia: " + pilha.isEmpty());


        System.out.println("\n=== TESTE COM NEGATIVOS ===\n");
        System.out.println(HEADER);
        System.out.println(SEPARATOR);

        MinMaxStack<Integer> p2 = new MinMaxStack<>();
        push(p2, -5);
        push(p2, -5);
        push(p2, 0);
        push(p2, 100);
        push(p2, -100);
        pop(p2);
        pop(p2);
        pop(p2);
        pop(p2);
        pop(p2);
        System.out.println(SEPARATOR);
        System.out.println("Pilha vazia: " + p2.isEmpty());
    }



    private static void push(MinMaxStack<Integer> pilha, int valor) {
        pilha.push(valor);
        imprimir("PUSH", valor, pilha);
    }

    private static void pop(MinMaxStack<Integer> pilha) {
        int removido = pilha.pop();
        imprimir("POP", removido, pilha);
    }

    private static void imprimir(String operacao, int valor, MinMaxStack<Integer> pilha) {
        String minStr = pilha.isEmpty() ? "-" : String.valueOf(pilha.min());
        String maxStr = pilha.isEmpty() ? "-" : String.valueOf(pilha.max());
        String pilhaStr = pilha.isEmpty() ? "[]" : pilha.toString();

        System.out.printf("%-12s %-18s %-10s %-10s %-20s%n",
                operacao, valor, minStr, maxStr, pilhaStr);
    }
}
