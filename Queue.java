/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//********************************************************************************
// CLASE: Queue (Queue.java)
//
// INFORMACIÓN SOBRE EL CURSO Y EL PROYECTO
// CSE205 Programación orientada al objeto y datos, Tercer Trimestre 2025
// Número de proyecto: 3
//
// AUTOR: John Bonnemaison, Kamila Moreta, Franco Lagos
//********************************************************************************
package p04;

/**
 * Queue.java
 * Implementa una cola FIFO (First-In, First-Out) utilizando DList.
 * Utilizada para almacenar la secuencia de tokens de la expresión.
 */
public class Queue<E> {
    
    private DList<E> list;

    public Queue() {
        list = new DList<>();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    // Encolar (agregar al final)
    public void enqueue(E data) {
        list.add(data);
    }

    // Desencolar (sacar del inicio)
    public E dequeue() {
        return list.removeFirst();
    }

    // Ver el primer elemento
    public E peek() {
        return list.getFirst();
    }
    
    @Override
    public String toString() {
        return "Queue: " + list.toString();
    }
}