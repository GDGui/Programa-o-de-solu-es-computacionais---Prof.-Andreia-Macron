//ler um 1 número e dizer se ele é positivo (>=0) ou negativo (<0)

import javax.swing.JOptionPane;

public class PositivoNegativo {
    public static void main(String[] args) {
        double numero = Double.parseDouble(JOptionPane.showInputDialog("Digite um numero: "));
        if (numero >= 0) {
            JOptionPane.showMessageDialog(null, numero + " Positivo");

        }
         else {
            JOptionPane.showMessageDialog(null, numero + " Negativo");
        }
    }
} 
      