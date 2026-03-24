package run;

import javax.swing.*;

public class Ejercicio3 {
    public static void main(String[] args) {
        double salario;
        float bono = 500f;
        float total;


        salario = Float.parseFloat(JOptionPane.showInputDialog(null, "Ingrese el salario del empleado: "));

        if (salario < 8000){
            JOptionPane.showMessageDialog(null,"El empleado ha adquirido el bono de 500, asi que su salario es de: " + (salario + bono) );

        }else {
            JOptionPane.showMessageDialog(null, "El empleado no adquirio el bono." );
        }

    }
}
