package run;

import javax.swing.*;

public class Ejercicio1 {
    public static void main(String[] args) {
        int numero;
        numero = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese el numero:"));
        if(numero % 2 == 0 ){
            JOptionPane.showMessageDialog(null, " Es un numero par");


        }else{
            JOptionPane.showMessageDialog(null, "Es un numero impar");
        }
    }
}
