package run;

import javax.swing.*;

public class Ejercicio2 {
    public static void main(String[] args) {
        int numero1, numero2;
        numero1 = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese el numero 1: "));
        numero2 = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese el numero 2: "));

        if (numero1 > numero2) {
            JOptionPane.showMessageDialog(null, "EL numero 1  es mayor que el numero 2 ");
        } else if (numero1 < numero2) {
            JOptionPane.showMessageDialog(null, "EL numero 2  es mayor que el numero 1 ");
        } else
            JOptionPane.showMessageDialog(null, "EL numero 1 es igual que el  numero 2 ");
    }
}
