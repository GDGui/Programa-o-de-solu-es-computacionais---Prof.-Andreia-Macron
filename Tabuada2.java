import javax.swing.JOptionPane;

public class Tabuada2 {
    public static void main(String[] args) {
        int numero = Integer.parseInt(
                JOptionPane.showInputDialog(" Digite um inteiro positivo."));
        while (numero < 0) {
            Integer.parseInt(JOptionPane.showInputDialog(" Tente Novamente"));
        }
        String s = ""; 
        for (int i = 0; i <= 10; i++) {
           s = s + numero + " x " + i + " = " + numero*i + "\n"; 
    }
    JOptionPane.showMessageDialog(null, s);
}
}