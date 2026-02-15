/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//********************************************************************************
// CLASE: LeftParen (LeftParen.java)
//
// INFORMACIÓN SOBRE EL CURSO Y EL PROYECTO
// CSE205 Programación orientada al objeto y datos, Tercer Trimestre 2025
// Número de proyecto: 3
//
// AUTOR: John Bonnemaison, Kamila Moreta, Franco Lagos
//********************************************************************************
package p04;

/**
 * Representa un paréntesis izquierdo '(' en la expresión.
 */
public class LeftParen extends Parenthesis {

    public LeftParen() {
    }

    /**
     * Retorna 5 como precedencia normal (alta prioridad al llegar).
     */
    @Override
    public int precedence() {
        return 5;
    }

    /**
     * Retorna 0 como precedencia en pila (baja prioridad una vez dentro).
     */
    @Override
    public int stackPrecedence() {
        return 0;
    }
}
