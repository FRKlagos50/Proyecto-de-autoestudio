/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//********************************************************************************
// CLASE: Expression (Expression.java)
//
// INFORMACIÓN SOBRE EL CURSO Y EL PROYECTO
// CSE205 Programación orientada al objeto y datos, Tercer Trimestre 2025
// Número de proyecto: 3
//
// AUTOR: John Bonnemaison, Kamila Moreta, Franco Lagos
//********************************************************************************
package p04;

/**
 * Representa una expresión infija que debe evaluarse.
 */
public class Expression {

    private Queue<Token> mTokenQueue;

    /**
     * Constructor: Toma una cadena, la tokeniza y llena la cola de tokens.
     * También maneja la distinción entre resta y negación.
     */
    public Expression(String pExprStr) {
        mTokenQueue = new Queue<>();
        Tokenizer tokenizer = new Tokenizer(pExprStr);
        
        Token prevToken = null;
        Token token = tokenizer.nextToken();
        
        while (token != null) {
            // Verificar si un operador '-' es negación o resta
            if (token instanceof SubOperator) {
                token = negationCheck(token, prevToken);
            }
            
            mTokenQueue.enqueue(token);
            prevToken = token;
            token = tokenizer.nextToken();
        }
    }

    /**
     * Evalúa la expresión almacenada en la cola de tokens y retorna el resultado.
     * Implementa el algoritmo de dos pilas (Operandos y Operadores).
     */
    public Double evaluate() {
        Stack<Operator> operatorStack = new Stack<>();
        Stack<Operand> operandStack = new Stack<>();

        // Limpiamos las pilas por seguridad (aunque son nuevas)
        // En una implementación real podríamos reutilizarlas, aquí son locales.

        // Procesamos la cola de tokens (que no se debe vaciar destructivamente si queremos reusarla,
        // pero queue.dequeue() la vacía. Según diseño, se evalúa una vez).
        
        // Necesitamos iterar sobre la cola. Como Queue no tiene iterador público fácil en nuestra
        // implementación básica, vamos a desencolar hasta que esté vacía.
        // NOTA: Si se necesita evaluar múltiples veces, deberíamos clonar la cola o no destruirla.
        // Asumiremos evaluación destructiva para este paso.
        
        while (!mTokenQueue.isEmpty()) {
            Token token = mTokenQueue.dequeue();

            if (token instanceof Operand) {
                operandStack.push((Operand) token);
            } else if (token instanceof LeftParen) {
                operatorStack.push((LeftParen) token);
            } else if (token instanceof RightParen) {
                // Procesar hasta encontrar el paréntesis izquierdo
                while (!operatorStack.isEmpty() && !(operatorStack.peek() instanceof LeftParen)) {
                    topEval(operatorStack, operandStack);
                }
                // Sacar el LeftParen de la pila
                if (!operatorStack.isEmpty()) {
                    operatorStack.pop(); 
                }
            } else if (token instanceof Operator) {
                Operator op = (Operator) token;
                // Mientras haya operadores en la pila con mayor o igual precedencia, evaluar
                while (keepEvaluating(operatorStack, op)) {
                    topEval(operatorStack, operandStack);
                }
                operatorStack.push(op);
            }
        }

        // Evaluar operadores restantes en la pila
        while (!operatorStack.isEmpty()) {
            topEval(operatorStack, operandStack);
        }

        // El resultado final debe ser el único elemento en la pila de operandos
        if (operandStack.isEmpty()) {
            return 0.0; // Expresión vacía
        }
        
        return operandStack.pop().getValue();
    }

    /**
     * Determina si debemos seguir evaluando operadores de la pila antes de empujar el nuevo.
     */
    private boolean keepEvaluating(Stack<Operator> pOperatorStack, Operator pOperator) {
        if (pOperatorStack.isEmpty()) {
            return false;
        }
        // Si el operador en la pila tiene mayor o igual precedencia (stackPrecedence), seguimos evaluando.
        // El pOperator usa su precedencia normal.
        return pOperatorStack.peek().stackPrecedence() >= pOperator.precedence();
    }

    /**
     * Ejecuta la operación superior de la pila de operadores usando operandos de la pila de operandos.
     */
    private void topEval(Stack<Operator> pOperatorStack, Stack<Operand> pOperandStack) {
        if (pOperatorStack.isEmpty()) return;

        Operator op = pOperatorStack.pop();
        
        // Si es un operador unario (Negación)
        if (op instanceof UnaryOperator) {
            if (!pOperandStack.isEmpty()) {
                Operand operand = pOperandStack.pop();
                Operand result = ((UnaryOperator) op).evaluate(operand);
                pOperandStack.push(result);
            }
        } 
        // Si es un operador binario (+, -, *, /)
        else if (op instanceof BinaryOperator) {
            if (!pOperandStack.isEmpty()) { // Necesitamos al menos un operando (derecho)
                Operand right = pOperandStack.pop();
                if (!pOperandStack.isEmpty()) { // Necesitamos el segundo (izquierdo)
                    Operand left = pOperandStack.pop();
                    Operand result = ((BinaryOperator) op).evaluate(left, right);
                    pOperandStack.push(result);
                } else {
                    // Error: falta operando izquierdo. Podríamos lanzar excepción.
                    // Por robustez simple, devolvemos el derecho a la pila o manejamos error.
                    pOperandStack.push(right); 
                }
            }
        }
    }

    /**
     * Verifica si un token '-' es una resta o una negación basándose en el token anterior.
     */
    private Token negationCheck(Token pToken, Token pPrevToken) {
        if (pToken instanceof SubOperator) {
            // Es una negación si:
            // 1. Es el primer token (pPrevToken es null)
            // 2. El anterior fue un Operador Binario (ej: 5 * -2)
            // 3. El anterior fue un Paréntesis Izquierdo (ej: (-5))
            // No es negación si el anterior es un operando o un paréntesis derecho.
            if (pPrevToken == null || pPrevToken instanceof BinaryOperator || pPrevToken instanceof LeftParen) {
                return new NegOperator();
            }
        }
        return pToken;
    }
}
