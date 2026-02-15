/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//********************************************************************************
// CLASE: RightParen (RightParen.java)
//
// INFORMACIÓN SOBRE EL CURSO Y EL PROYECTO
// CSE205 Programación orientada al objeto y datos, Tercer Trimestre 2025
// Número de proyecto: 3
//
// AUTOR: John Bonnemaison, Kamila Moreta, Franco Lagos
//********************************************************************************
package p04;

/**
 * Representa un paréntesis derecho ')' en la expresión.
 */
public class RightParen extends Parenthesis {

    public RightParen() {
    }

    @Override
    public int precedence() {
        return 1;
    }

    @Override
    public int stackPrecedence() {
        return 1;
    }
}