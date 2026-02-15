/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//********************************************************************************
// CLASE: BinaryOperator (BinaryOperator.java)
//
// INFORMACIÓN SOBRE EL CURSO Y EL PROYECTO
// CSE205 Programación orientada al objeto y datos, Tercer Trimestre 2025
// Número de proyecto: 3
//
// AUTOR: John Bonnemaison, Kamila Moreta, Franco Lagos
//********************************************************************************
package p04;

/**
 * Superclase abstracta para todos los operadores binarios (+, -, *, /).
 */
public abstract class BinaryOperator extends Operator {

    public BinaryOperator() {
    }

    /**
     * Evalúa la operación binaria dados dos operandos.
     * @param pLhsOperand Operando izquierdo (Left Hand Side)
     * @param pRhsOperand Operando derecho (Right Hand Side)
     * @return Nuevo Operand con el resultado.
     */
    public abstract Operand evaluate(Operand pLhsOperand, Operand pRhsOperand);

    @Override
    public boolean isBinaryOperator() {
        return true;
    }
}
