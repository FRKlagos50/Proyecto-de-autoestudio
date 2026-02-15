/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//********************************************************************************
// CLASE: Parenthesis (Parenthesis.java)
//
// INFORMACIÓN SOBRE EL CURSO Y EL PROYECTO
// CSE205 Programación orientada al objeto y datos, Tercer Trimestre 2025
// Número de proyecto: 3
//
// AUTOR: John Bonnemaison, Kamila Moreta, Franco Lagos
//********************************************************************************
package p04;

/**
 * Superclase para los paréntesis izquierdo y derecho.
 * Hereda de Operator para poder ser almacenado en la pila de operadores.
 */
public abstract class Parenthesis extends Operator {

    public Parenthesis() {
    }

    /**
     * Los paréntesis no son operadores binarios.
     */
    @Override
    public boolean isBinaryOperator() {
        return false;
    }
    
    // Los métodos precedence() y stackPrecedence() deben ser implementados por las subclases concretas.
}