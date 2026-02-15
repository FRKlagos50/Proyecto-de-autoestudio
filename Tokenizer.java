/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//********************************************************************************
// CLASE: Tokenizer (Tokenizer.java)
//
// INFORMACIÓN SOBRE EL CURSO Y EL PROYECTO
// CSE205 Programación orientada al objeto y datos, Tercer Trimestre 2025
// Número de proyecto: 3
//
// AUTOR: John Bonnemaison, Kamila Moreta, Franco Lagos
//********************************************************************************
package p04;

/**
 * La clase Tokenizer escanea una cadena que contiene una expresión infija y la
 * descompone en tokens (Operandos u Operadores).
 */
public class Tokenizer {

    private static final int STATE_DOUBLE = 0;
    private static final int STATE_END = 1;
    private static final int STATE_START = 2;

    private int mIndex;
    private String mString;

    /**
     * Constructor.
     * @param pString La cadena de expresión a tokenizar.
     */
    public Tokenizer(String pString) {
        mString = pString;
        mIndex = 0;
    }

    /**
     * Retorna el siguiente token de la cadena. Retorna null si no hay más tokens.
     */
    public Token nextToken() {
        // Saltamos los espacios en blanco
        while (mIndex < mString.length() && Character.isWhitespace(mString.charAt(mIndex))) {
            mIndex++;
        }

        if (mIndex >= mString.length()) {
            return null;
        }

        char ch = nextChar();

        // Si es un dígito o un punto decimal, es un número (Operand)
        if (Character.isDigit(ch) || ch == '.') {
            // Retrocedemos el carácter para leer el número completo
            ungetchar();
            return readOperand();
        } 
        // Si no, es un operador o paréntesis
        else {
            switch (ch) {
                case '(':
                    return new LeftParen();
                case ')':
                    return new RightParen();
                case '+':
                    return new AddOperator();
                case '-':
                    // Nota: El Tokenizer siempre retorna SubOperator para el signo menos.
                    // La clase Expression decidirá si es resta o negación basándose en el contexto.
                    return new SubOperator();
                case '*':
                    return new MultOperator();
                case '/':
                    return new DivOperator();
                default:
                    // Carácter desconocido, lo ignoramos o podríamos lanzar excepción.
                    // Para este proyecto, simplemente pasamos al siguiente.
                    return nextToken();
            }
        }
    }

    /**
     * Lee un número completo (entero o decimal) de la cadena.
     */
    private Operand readOperand() {
        StringBuilder sb = new StringBuilder();
        boolean decimalFound = false;

        while (mIndex < mString.length()) {
            char ch = peekNext();
            if (Character.isDigit(ch)) {
                sb.append(nextChar());
            } else if (ch == '.') {
                if (!decimalFound) {
                    sb.append(nextChar());
                    decimalFound = true;
                } else {
                    break; // Segundo punto decimal, terminamos de leer este número
                }
            } else {
                break; // No es parte de un número
            }
        }
        
        try {
            Double value = Double.valueOf(sb.toString());
            return new Operand(value);
        } catch (NumberFormatException e) {
            return new Operand(0.0); // En caso de error
        }
    }

    /**
     * Retorna el carácter actual y avanza el índice.
     */
    private char nextChar() {
        if (mIndex < mString.length()) {
            return mString.charAt(mIndex++);
        }
        return '\0';
    }

    /**
     * Mira el siguiente carácter sin avanzar el índice.
     */
    private char peekNext() {
        if (mIndex < mString.length()) {
            return mString.charAt(mIndex);
        }
        return '\0';
    }

    /**
     * Retrocede el índice una posición.
     */
    private void ungetchar() {
        if (mIndex > 0) {
            mIndex--;
        }
    }
}
