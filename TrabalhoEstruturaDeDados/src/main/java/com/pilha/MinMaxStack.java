package com.pilha;

import java.util.EmptyStackException;
import java.util.Stack;


public class MinMaxStack<T extends Comparable<T>> {


    private final Stack<T> mainStack = new Stack<>();


    private final Stack<T> minStack = new Stack<>();


    private final Stack<T> maxStack = new Stack<>();

    // ---------------------------------------------------------------

    public void push(T value) {
        if (value == null) throw new IllegalArgumentException("Valor não pode ser nulo.");

        mainStack.push(value);

        // Mínimo: empilha o menor entre o novo valor e o topo atual de minStack
        if (minStack.isEmpty() || value.compareTo(minStack.peek()) <= 0) {
            minStack.push(value);
        } else {
            minStack.push(minStack.peek()); // replica o mínimo vigente
        }

        // Máximo: empilha o maior entre o novo valor e o topo atual de maxStack
        if (maxStack.isEmpty() || value.compareTo(maxStack.peek()) >= 0) {
            maxStack.push(value);
        } else {
            maxStack.push(maxStack.peek()); // replica o máximo vigente
        }
    }

    // ---------------------------------------------------------------

    public T pop() {
        if (isEmpty()) throw new EmptyStackException();
        minStack.pop();
        maxStack.pop();
        return mainStack.pop();
    }

    // ---------------------------------------------------------------

    public T peek() {
        if (isEmpty()) throw new EmptyStackException();
        return mainStack.peek();
    }

    // ---------------------------------------------------------------


    public T min() {
        if (isEmpty()) throw new EmptyStackException();
        return minStack.peek();
    }

    // ---------------------------------------------------------------

    public T max() {
        if (isEmpty()) throw new EmptyStackException();
        return maxStack.peek();
    }

    // ---------------------------------------------------------------

    public boolean isEmpty() {
        return mainStack.isEmpty();
    }

    public int size() {
        return mainStack.size();
    }

    @Override
    public String toString() {
        return mainStack.toString();
    }
}
