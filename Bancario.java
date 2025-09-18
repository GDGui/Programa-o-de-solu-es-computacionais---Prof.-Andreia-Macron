   import javax.swing.JOptionPane;

public class Bancario {
    public static void main(String[] args) {
        double saldo;
        double cheque;
        double saque;
        int saldo1 = 1000;
        int cheque1 = 200;

        String login = JOptionPane.showInputDialog("Seja bem vindo ao Menu ");
        int menu = Integer.parseInt(JOptionPane.showInputDialog("Digite um número: 1/2/3"));
 
        switch (menu) {
            case 1: 
            JOptionPane.showMessageDialog(null, "Seu saldo é: " + saldo1);
             break;
            case 2: 
            JOptionPane.showMessageDialog(null, " O valor do cheque é: " + cheque1);
            break;
            case 3:
            JOptionPane.showMessageDialog(null, "Deseja fazer um saque? Quanto?");
        
        }

    }

}

