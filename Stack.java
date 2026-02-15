/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//********************************************************************************
// CLASE: Stack (Stack.java)
//
// INFORMACIÓN SOBRE EL CURSO Y EL PROYECTO
// CSE205 Programación orientada al objeto y datos, Tercer Trimestre 2025
// Número de proyecto: 3
//
// AUTOR: John Bonnemaison, Kamila Moreta, Franco Lagos
//********************************************************************************
package p04;

/**
 * Stack.java
 * Implementa una pila LIFO (Last-In, First-Out) utilizando DList.
 * Requerida para el algoritmo de evaluación de expresiones.
 */
public class Stack<E> {
    
    // Composición: La pila "tiene una" DList
    private DList<E> list;

    public Stack() {
        list = new DList<>();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    // Empujar un elemento a la pila
    public void push(E data) {
        list.add(data); // Agregamos al final (top de la pila)
    }

    // Sacar el elemento superior
    public E pop() {
        return list.removeLast();
    }

    // Ver el elemento superior sin sacarlo
    public E peek() {
        return list.getLast();
    }
    
    @Override
    public String toString() {
        return "Stack: " + list.toString();
    }
}