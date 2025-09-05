/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package numeromayor4;
/**
 * @author juanse
 * fecha: viernes 05 de septiembre de 2025
 * requerimiento: Pedir dos numeros e inidicar cuál es el mayor o si son iguales
 */
import javax.swing.JOptionPane;
public class NumeroMayor4 {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // ENTRADAS
        int numero1 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el primer número"));
        int numero2 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el segundo número"));
        // PROCESOS Y SALIDAS
        if (numero1 == numero2) {
            JOptionPane.showMessageDialog(null, "Ambos números son iguales: " + numero1);
        } else if (numero1 > numero2) {
            JOptionPane.showMessageDialog(null, "El primer número es mayor: " + numero1);
        } else {
            JOptionPane.showMessageDialog(null, "El segundo número es mayor: " + numero2);
        }
    }
}
