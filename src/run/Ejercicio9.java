package run;

import javax.swing.*;
import java.util.jar.JarOutputStream;

public class Ejercicio9 {
    public static void main(String[] args) {
        int puntaje;

        puntaje = Integer.parseInt(JOptionPane.showInputDialog(null, "Ingrese el puntaje: "));

        if (puntaje >= 90 && puntaje <= 100){
            JOptionPane.showMessageDialog(null,"Excelente puntaje. "+"Felicidades");

        }else if (puntaje >= 70){
            JOptionPane.showMessageDialog(null, " Buena. Siga trabajando");

        }else if (puntaje <= 60){
            JOptionPane.showMessageDialog(null, " Regular. Hay que mejorar");

        }else {
            JOptionPane.showMessageDialog(null, " Puntaje invalido. Busca tu casa ");

        }

    }
}
