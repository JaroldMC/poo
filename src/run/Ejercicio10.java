package run;

import javax.swing.*;

public class Ejercicio10 {
    public static void main(String[] args) {
        int edad;
        edad = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese su edad: "));

        if (edad >= 18){
            JOptionPane.showMessageDialog(null,"Es mayor de edad");

        }else {
            JOptionPane.showMessageDialog(null,"Es menor de edad.");
        }

    }
}
