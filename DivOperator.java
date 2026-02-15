/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//********************************************************************************
// CLASE: DivOperator (DivOperator.java)
//
// INFORMACIÓN SOBRE EL CURSO Y EL PROYECTO
// CSE205 Programación orientada al objeto y datos, Tercer Trimestre 2025
// Número de proyecto: 3
//
// AUTOR: John Bonnemaison, Kamila Moreta, Franco Lagos
//********************************************************************************
package p04;

/**
 * Implementa el operador de división.
 */
public class DivOperator extends BinaryOperator {

    public DivOperator() {
    }

    @Override
    public Operand evaluate(Operand pLhsOperand, Operand pRhsOperand) {
        if (pRhsOperand.getValue() == 0) {
            // Manejo básico de división por cero retornando Infinity o NaN según el estándar de Double
            return new Operand(pLhsOperand.getValue() / pRhsOperand.getValue());
        }
        return new Operand(pLhsOperand.getValue() / pRhsOperand.getValue());
    }

    @Override
    public int precedence() {
        return 3;
    }

    @Override
    public int stackPrecedence() {
        return 3;
    }
}