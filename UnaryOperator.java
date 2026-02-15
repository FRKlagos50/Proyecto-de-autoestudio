/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//********************************************************************************
// CLASE: UnaryOperator (UnaryOperator.java)
//
// INFORMACIÓN SOBRE EL CURSO Y EL PROYECTO
// CSE205 Programación orientada al objeto y datos, Tercer Trimestre 2025
// Número de proyecto: 3
//
// AUTOR: John Bonnemaison, Kamila Moreta, Franco Lagos
//********************************************************************************
package p04;

/**
 * Superclase abstracta para operadores unarios (como la negación).
 */
public abstract class UnaryOperator extends Operator {

    public UnaryOperator() {
    }

    /**
     * Evalúa la operación unaria dado un solo operando.
     */
    public abstract Operand evaluate(Operand pOperand);

    @Override
    public boolean isBinaryOperator() {
        return false;
    }
}