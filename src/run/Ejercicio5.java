package run;

import javax.swing.*;
import java.awt.*;

public class Ejercicio5 {
    public static void main(String[] args) {
        int anio;
        boolean bisiesto;

        anio = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese un anio"));
        bisiesto = (anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0);

        if (bisiesto) {
            JOptionPane.showMessageDialog(null, "EL anio es biesto. ");

        } else
            JOptionPane.showMessageDialog(null,"El anio no es bisiesto.");
        }
    }
