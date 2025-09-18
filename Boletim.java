import javax.swing.JOptionPane;

public class Boletim {
    public static void main (String[] args) {
       //declaração de váriaveis 
        String strNota1; 
        Double nota1, nota2;
        // entrada de dados
        strNota1 = JOptionPane.showInputDialog("Digite a primeira nota: ");
        nota1 = Double.parseDouble(strNota1);
        nota2 = Double.parseDouble(JOptionPane.showInputDialog("Digite a nota 2: "));
        //processamento 
        Double media = (nota1 + nota2) / 2; 

        if (media >= 7.0) {
            JOptionPane.showMessageDialog(null, "aprovado com media: " + media);
        }
          else {
            JOptionPane.showMessageDialog(null, " reprovado com media " + media);

          }
        
        }

    }
