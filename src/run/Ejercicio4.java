package run;

import javax.swing.*;

public class Ejercicio4 {
    public static void main(String[] args) {
        double numero;

        numero = Double.parseDouble(JOptionPane.showInputDialog(null, "Ingrese el numero :"));
        if(numero > 0){
            JOptionPane.showMessageDialog(null,"El numero es Positivo.");

        }else if (numero < 0){
            JOptionPane.showMessageDialog(null," el numero es negativo. ");

        }else
            JOptionPane.showMessageDialog(null, "Si el numero es igual a cero");
        }
    }

