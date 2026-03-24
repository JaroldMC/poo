package run;

import javax.swing.*;

public class EJercicio7 {
    public static void main(String[] args) {
        String Usuario, contraseña;


        String Usuario_COrrecto = "Rivas";
        String contraseña_definida = "123";

        Usuario = JOptionPane.showInputDialog(null,"Ingrese el usuario: ");
        contraseña = JOptionPane.showInputDialog(null,"Ingrese la contraseña : ");

        if (Usuario.equals(Usuario_COrrecto) && contraseña.equals(contraseña_definida))   {
            JOptionPane.showMessageDialog(null, "Acceso permitido.");

        }else {
            JOptionPane.showMessageDialog(null, "Acceso denegado.");
        }

    }
}









