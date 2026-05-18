package com.pilha;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.EmptyStackException;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("MinMaxStack – Testes Unitários")
class MinMaxStackTest {

    private MinMaxStack<Integer> pilha;

    @BeforeEach
    void setUp() {
        pilha = new MinMaxStack<>();
    }

    @Test
    @DisplayName("Pilha inicia vazia")
    void pilhaIniciaVazia() {
        assertTrue(pilha.isEmpty());
        assertEquals(0, pilha.size());
    }

    @Test
    @DisplayName("Push único: min e max iguais ao valor")
    void pushUnico() {
        pilha.push(42);
        assertEquals(42, pilha.min());
        assertEquals(42, pilha.max());
        assertEquals(1, pilha.size());
    }

    @Test
    @DisplayName("Min e Max corretos após múltiplos pushes")
    void minMaxAposPushes() {
        pilha.push(5);
        pilha.push(3);
        pilha.push(7);
        pilha.push(1);
        pilha.push(9);

        assertEquals(1, pilha.min());
        assertEquals(9, pilha.max());
    }

    @Test
    @DisplayName("Min se atualiza após remover o elemento mínimo")
    void minAtualizaAposPopDoMinimo() {
        pilha.push(5);
        pilha.push(3);
        pilha.push(1); // mínimo

        assertEquals(1, pilha.min());
        pilha.pop(); // remove 1
        assertEquals(3, pilha.min());
        pilha.pop(); // remove 3
        assertEquals(5, pilha.min());
    }

    @Test
    @DisplayName("Max se atualiza após remover o elemento máximo")
    void maxAtualizaAposPopDoMaximo() {
        pilha.push(5);
        pilha.push(9);
        pilha.push(3); // não é max

        assertEquals(9, pilha.max());
        pilha.pop(); // remove 3
        assertEquals(9, pilha.max());
        pilha.pop(); // remove 9
        assertEquals(5, pilha.max());
    }

    @Test
    @DisplayName("Valores repetidos são tratados corretamente")
    void valoresRepetidos() {
        pilha.push(4);
        pilha.push(4);
        pilha.push(4);

        assertEquals(4, pilha.min());
        assertEquals(4, pilha.max());

        pilha.pop();
        assertEquals(4, pilha.min());
        assertEquals(4, pilha.max());

        pilha.pop();
        assertEquals(4, pilha.min());
        assertEquals(4, pilha.max());
    }

    @Test
    @DisplayName("Valores negativos são tratados corretamente")
    void valoresNegativos() {
        pilha.push(-3);
        pilha.push(-1);
        pilha.push(-7);

        assertEquals(-7, pilha.min());
        assertEquals(-1, pilha.max());
    }

    @Test
    @DisplayName("EmptyStackException ao chamar min() em pilha vazia")
    void minEmPilhaVazia() {
        assertThrows(EmptyStackException.class, () -> pilha.min());
    }

    @Test
    @DisplayName("EmptyStackException ao chamar max() em pilha vazia")
    void maxEmPilhaVazia() {
        assertThrows(EmptyStackException.class, () -> pilha.max());
    }

    @Test
    @DisplayName("EmptyStackException ao chamar pop() em pilha vazia")
    void popEmPilhaVazia() {
        assertThrows(EmptyStackException.class, () -> pilha.pop());
    }

    @Test
    @DisplayName("IllegalArgumentException ao inserir valor nulo")
    void pushNulo() {
        assertThrows(IllegalArgumentException.class, () -> pilha.push(null));
    }

    @Test
    @DisplayName("peek() não remove o elemento")
    void peekNaoRemove() {
        pilha.push(10);
        pilha.push(20);
        assertEquals(20, pilha.peek());
        assertEquals(2, pilha.size());
    }

    @Test
    @DisplayName("Sequência completa push/pop mantém min e max corretos")
    void sequenciaCompletaPushPop() {
        pilha.push(5);
        pilha.push(3);
        pilha.push(7);
        pilha.push(1);
        pilha.push(10);

        assertEquals(1,  pilha.min());
        assertEquals(10, pilha.max());

        pilha.pop(); // remove 10
        assertEquals(1, pilha.min());
        assertEquals(7, pilha.max());

        pilha.pop(); // remove 1
        assertEquals(3, pilha.min());
        assertEquals(7, pilha.max());

        pilha.pop(); // remove 7
        assertEquals(3, pilha.min());
        assertEquals(5, pilha.max());
    }
}
