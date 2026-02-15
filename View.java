/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//********************************************************************************
// CLASE: View (View.java)
//
// INFORMACIÓN SOBRE EL CURSO Y EL PROYECTO
// CSE205 Programación orientada al objeto y datos, Tercer Trimestre 2025
// Número de proyecto: 3
//
// AUTOR: John Bonnemaison, Kamila Moreta, Franco Lagos
//********************************************************************************
package p04;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.Dimension;

/**
 * La clase View implementa la GUI (Interfaz Gráfica de Usuario).
 * Hereda de JFrame e implementa ActionListener para responder a eventos de botones.
 */
public class View extends JFrame implements ActionListener {

    public static final int FRAME_WIDTH = 500;
    public static final int FRAME_HEIGHT = 180;

    // Componentes de la GUI
    private JButton mClearButton;
    private JButton mEvalButton;
    private JTextField mInputText;
    private JButton mExitButton;
    private Main mMain;
    private JLabel mResultLabel;

    /**
     * Constructor de la Vista.
     * @param pMain Referencia a la clase principal Main.
     */
    public View(Main pMain) {
        // Guardar referencia a Main para poder llamar a exit()
        mMain = pMain;

        // Configuración básica del panel principal usando BoxLayout vertical
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        
        // --- Panel de Entrada ---
        JPanel inputPanel = new JPanel();
        mInputText = new JTextField(40); // Ancho aproximado
        // Permitir evaluar al presionar Enter
        mInputText.addActionListener(this); 
        inputPanel.add(mInputText);
        
        // --- Panel de Resultados ---
        JPanel resultPanel = new JPanel();
        // Usamos una etiqueta vacía inicialmente
        mResultLabel = new JLabel(""); 
        resultPanel.add(new JLabel("Resultado: "));
        resultPanel.add(mResultLabel);

        // --- Panel de Botones ---
        JPanel buttonPanel = new JPanel();
        
        mClearButton = new JButton("Borrar");
        mClearButton.addActionListener(this);
        
        mEvalButton = new JButton("Evaluar");
        mEvalButton.addActionListener(this);
        
        mExitButton = new JButton("Salir");
        mExitButton.addActionListener(this);

        buttonPanel.add(mClearButton);
        buttonPanel.add(mEvalButton);
        buttonPanel.add(mExitButton);

        // Agregar sub-paneles al panel principal con espaciado
        panel.add(Box.createVerticalStrut(10));
        panel.add(inputPanel);
        panel.add(resultPanel);
        panel.add(buttonPanel);
        panel.add(Box.createVerticalStrut(10));

        // Configuración final del JFrame
        setTitle("Calculadora de Expresiones - Parte A");
        setSize(FRAME_WIDTH, FRAME_HEIGHT);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        add(panel);
        // Centrar en pantalla
        setLocationRelativeTo(null); 
    }

    /**
     * Manejador de eventos para los botones.
     */
    @Override
    public void actionPerformed(ActionEvent pEvent) {
        Object source = pEvent.getSource();

        if (source == mClearButton) {
            clear();
        } else if (source == mEvalButton || source == mInputText) {
            evaluate();
        } else if (source == mExitButton) {
            mMain.exit();
        }
    }

    /**
     * Borra el campo de texto y la etiqueta de resultado.
     */
    private void clear() {
        mInputText.setText("");
        mResultLabel.setText("");
    }

    /**
     * Obtiene la expresión, la evalúa y muestra el resultado.
     */
    private void evaluate() {
        String exprStr = mInputText.getText();
        
        // Si está vacío, no hacer nada
        if (exprStr == null || exprStr.trim().isEmpty()) {
            return;
        }

        try {
            Expression expr = new Expression(exprStr);
            Double result = expr.evaluate();
            
            // Mostrar resultado. Si es entero (ej: 5.0), mostrar como entero (5)
            if (result % 1 == 0) {
                mResultLabel.setText(String.valueOf(result.intValue()));
            } else {
                mResultLabel.setText(String.valueOf(result));
            }
            
        } catch (Exception e) {
            // Aunque las instrucciones dicen que no probemos con expresiones inválidas,
            // es buena práctica capturar errores inesperados.
            messageBox("Error al evaluar: " + e.getMessage());
            mResultLabel.setText("Error");
        }
    }

    /**
     * Muestra un cuadro de diálogo con un mensaje.
     */
    public void messageBox(String pMessage) {
        JOptionPane.showMessageDialog(this, pMessage, "Mensaje", JOptionPane.INFORMATION_MESSAGE);
    }
}
