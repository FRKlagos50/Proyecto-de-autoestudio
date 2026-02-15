/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//********************************************************************************
// CLASE: Main (Main.java)
//
// INFORMACIÓN SOBRE EL CURSO Y EL PROYECTO
// CSE205 Programación orientada al objeto y datos, Tercer Trimestre 2025
// Número de proyecto: 3
//
// AUTOR: John Bonnemaison, Kamila Moreta, Franco Lagos
//********************************************************************************
package p04;

/**
 * La clase Main contiene el método main() que instancia un objeto de la clase Main
 * y llama a run() sobre ese objeto.
 */
public class Main {

    private View mView;

    /**
     * Punto de entrada del programa.
     */
    public static void main(String[] args) {
        // Instanciar Main y ejecutarlo
        new Main().run();
    }

    /**
     * Método para terminar la aplicación.
     */
    public void exit() {
        // Liberar recursos de la vista si es necesario
        if (mView != null) {
            mView.dispose();
        }
        System.exit(0);
    }

    /**
     * Retorna la referencia a la vista.
     */
    private View getView() {
        return mView;
    }

    /**
     * Crea la vista y la hace visible.
     */
    private void run() {
        // Crear la vista pasando una referencia a este objeto Main
        setView(new View(this));
        
        // Hacer visible la vista
        getView().setVisible(true);
    }

    /**
     * Establece la vista.
     */
    private void setView(View pView) {
        mView = pView;
    }
}