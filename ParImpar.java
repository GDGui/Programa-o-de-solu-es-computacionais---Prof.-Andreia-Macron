import javax.swing.JOptionPane;

public class ParImpar {
    public static void main(String[] args) {
        int numero = Integer.parseInt(JOptionPane.showInputDialog(" Digite um numero Inteiro: "));

        int resto = numero % 2;

        if (resto == 0) {
            JOptionPane.showMessageDialog(null, numero + " e par ");
        } else {
            JOptionPane.showMessageDialog(null, numero + " e impar ");
        }

    }

}
