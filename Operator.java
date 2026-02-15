/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//********************************************************************************
// CLASE: Operator (Operator.java)
//
// INFORMACIÓN SOBRE EL CURSO Y EL PROYECTO
// CSE205 Programación orientada al objeto y datos, Tercer Trimestre 2025
// Número de proyecto: 3
//
// AUTOR: John Bonnemaison, Kamila Moreta, Franco Lagos
//********************************************************************************
package p04;

/**
 * Operator es la superclase abstracta de todos los operadores (binarios y unarios) y paréntesis.
 * Define la interfaz común para verificar si es binario y obtener precedencias.
 */
public abstract class Operator extends Token {

    public Operator() {
    }

    /**
     * Retorna true si el operador es binario, false en caso contrario.
     */
    public abstract boolean isBinaryOperator();

    /**
     * Retorna el nivel de precedencia normal del operador.
     */
    public abstract int precedence();

    /**
     * Retorna el nivel de precedencia del operador cuando está en la pila.
     */
    public abstract int stackPrecedence();
}