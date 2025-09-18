import javax.swing.JOptionPane;

public class Exercicio {
    public static void main(String[] args) {
        
        String aluno1 = JOptionPane.showInputDialog("Voce e estudante? S/N ");
        int ingresso = 20;
        
      if (aluno1.equals("Sim")) { 
          JOptionPane.showMessageDialog(null, "Voce pagara com desconto: " + (ingresso/2));
      } else {
            JOptionPane.showMessageDialog(null, "Voce pagara: " + ingresso);
        }
    }
    
}
