import javax.swing.JOptionPane;

public class Divisao {
    public static void main(String[] args) {
        
        int numero1 = Integer.parseInt(JOptionPane.showInputDialog("Digite o primeiro numero: ")); 
        int numero2 = Integer.parseInt(JOptionPane.showInputDialog("Digite o segundo numero: ")); 

        if (numero2 != 0 ) {
            JOptionPane.showMessageDialog(null, " Resultado igual: " + numero1 / numero2 );
        }
            else {
                JOptionPane.showMessageDialog(null, " Nao existe divisao por 0 ");
            }
        }
    }
