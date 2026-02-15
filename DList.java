/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//********************************************************************************
// CLASE: DList (DList.java)
//
// INFORMACIÓN SOBRE EL CURSO Y EL PROYECTO
// CSE205 Programación orientada al objeto y datos, Tercer Trimestre 2025
// Número de proyecto: 3
//
// AUTOR: John Bonnemaison, Kamila Moreta, Franco Lagos
//********************************************************************************
package p04;

/**
 * DList.java
 * Implementa una lista doblemente enlazada genérica.
 * Esta clase sirve como base para las estructuras Stack y Queue.
 */
public class DList<E> {

    // Clase interna para el Nodo
    private class Node<E> {
        E data;
        Node<E> next;
        Node<E> prev;

        public Node(E data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    private Node<E> head;
    private Node<E> tail;
    private int size;

    public DList() {
        head = null;
        tail = null;
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    // Agrega al final de la lista
    public void add(E data) {
        Node<E> newNode = new Node<>(data);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
    }

    // Agrega al inicio (útil para pilas)
    public void addFirst(E data) {
        Node<E> newNode = new Node<>(data);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
    }

    // Elimina y retorna el último elemento
    public E removeLast() {
        if (isEmpty()) return null;
        E data = tail.data;
        if (head == tail) {
            head = tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;
        }
        size--;
        return data;
    }

    // Elimina y retorna el primer elemento
    public E removeFirst() {
        if (isEmpty()) return null;
        E data = head.data;
        if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }
        size--;
        return data;
    }

    // Obtener el último elemento sin eliminarlo
    public E getLast() {
        if (isEmpty()) return null;
        return tail.data;
    }

    // Obtener el primer elemento sin eliminarlo
    public E getFirst() {
        if (isEmpty()) return null;
        return head.data;
    }
    
    // Obtener elemento en índice específico (útil para iterar si es necesario)
    public E get(int index) {
        if (index < 0 || index >= size) return null;
        Node<E> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node<E> current = head;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) sb.append(", ");
            current = current.next;
        }
        sb.append("]");
        return sb.toString();
    }
}