import javax.swing.JOptionPane;

public class Carteira {
    public static void main(String[] args) {
      
        int idade = Integer.parseInt(JOptionPane.showInputDialog("Informe sua idade: "));
        
        if (idade >= 18) {
            JOptionPane.showMessageDialog(null,"Voce tem: " + idade + "Anos e pode dirigir ");
        } 
         else {
            JOptionPane.showMessageDialog(null,"Voce nao tem idade para dirigir.");
         }
        

    }
}
