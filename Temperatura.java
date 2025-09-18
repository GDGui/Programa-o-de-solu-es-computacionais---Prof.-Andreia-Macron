import javax.swing.JOptionPane;

public class Temperatura {
    public static void main(String[] args) {
        int temp1 = Integer.parseInt(JOptionPane.showInputDialog(" Informe a temperatura: "));

        if (temp1  <= 15) {
            JOptionPane.showMessageDialog(null, "Esta Frio");
        }
        else if (( temp1 >=15) && ( temp1 <=30 )) {
            JOptionPane.showMessageDialog(null,"Temperatura agradavel");
        }
        else if (temp1 >=30) {
            JOptionPane.showMessageDialog(null,"Esta Quente");

        }
    }

}