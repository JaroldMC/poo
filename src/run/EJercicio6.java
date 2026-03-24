package run;

import javax.swing.*;

public class EJercicio6 {
    public static void main(String[] args) {
        double nota1, nota2, nota3, promedio;

        nota1 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la nota numero 1: "));
        nota2 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la nota numero 2: "));
        nota3 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la nota numero 3: "));

        promedio = (nota1 + nota2 + nota3 ) / 3;

        if(promedio >= 70){
            JOptionPane.showMessageDialog(null,"Aprobado.");
        }else {
            JOptionPane.showMessageDialog(null, "Reprobado.");
        }


    }
}
