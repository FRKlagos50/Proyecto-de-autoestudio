/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//********************************************************************************
// CLASE: Operand (Operand.java)
//
// INFORMACIÓN SOBRE EL CURSO Y EL PROYECTO
// CSE205 Programación orientada al objeto y datos, Tercer Trimestre 2025
// Número de proyecto: 3
//
// AUTOR: John Bonnemaison, Kamila Moreta, Franco Lagos
//********************************************************************************
package p04;

/**
 * Un operando es un valor numérico representado como un Double.
 */
public class Operand extends Token {

    private Double mValue;

    /**
     * Constructor que inicializa el valor del operando.
     */
    public Operand(Double pValue) {
        mValue = pValue;
    }

    /**
     * Retorna el valor numérico de este operando.
     */
    public Double getValue() {
        return mValue;
    }

    /**
     * Establece un nuevo valor para este operando.
     */
    public void setValue(Double pValue) {
        mValue = pValue;
    }
}