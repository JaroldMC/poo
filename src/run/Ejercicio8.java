package run;

import javax.swing.*;

public class Ejercicio8 {
    public static void main(String[] args) {

        double total_compra, descuento, total_pagar;

        total_compra = Double.parseDouble(JOptionPane.showInputDialog(null, "Ingrese el total de la compra:"));

        if (total_compra > 1000) {
            descuento = total_compra * 0.10;
            JOptionPane.showMessageDialog(null, "Aplica descuento del 10%");
        } else {
            descuento = 0;
            JOptionPane.showMessageDialog(null, "No aplica descuento");
        }

        total_pagar = total_compra - descuento;

        JOptionPane.showMessageDialog(null, "Total de compra: " + total_compra +  "\nDescuento: " + descuento +
                "\nTotal a pagar: " + total_pagar);


    }
}