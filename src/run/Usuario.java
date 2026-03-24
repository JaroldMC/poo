package run;

import javax.swing.*;

public class Usuario {
    public static void main(String[] args) {
        String Usuario, contrasena;
        String usuarioCorrecto = "Bro";
        String contrasenaCorrecta = "121";
        Usuario = JOptionPane.showInputDialog(null,"Ingrese su usuario: ");
        contrasena = JOptionPane.showInputDialog(null,"Ingrese la contrasena : ");


        if(Usuario.equals(usuarioCorrecto) && contrasena.equals(contrasenaCorrecta)){
            JOptionPane.showMessageDialog(null,"Acceso permitido. ");

        }else if (Usuario.equals(usuarioCorrecto) && !contrasena.equals(contrasenaCorrecta)){
            JOptionPane.showMessageDialog(null,"Error contrasena incorrecta. ");
        }else if (!Usuario.equals(usuarioCorrecto) && contrasena.equals(contrasenaCorrecta)) {
            JOptionPane.showMessageDialog(null, "Error usuario incorrecto. ");
        }else {
            JOptionPane.showMessageDialog(null, "Error: Usuario y contrasena incorrecos." +
                    "Vuelva a intentarlo");
        }
    }
}
