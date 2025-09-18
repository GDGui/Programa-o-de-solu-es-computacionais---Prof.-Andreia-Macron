
import javax.swing.JOptionPane;

public class ReajusteSalario {
    public static void main (String[] args) {
    //declarar variáveis. 
        double salarioAtual, percentualReajuste, novoSalario, valorReajuste;
    //sempre especificar qual é a variável, ( inteira, real(double) boolean,String, Concatenar.)

        salarioAtual = Double.parseDouble(JOptionPane.showInputDialog)("Digite o salário Atual"));

        percentualReajuste = Double.parseDouble(JOptionPane.showInputDialog)("Digite o percentual de reajuste."));
        //Processamento
        
        valorReajuste = percentualReajuste * salarioAtual / 100; 
        novoSalario = salarioAtual + valorReajuste; 
        //Saídas

        JOptionPane.showMessageDialog(null, "Valor do Reajuste: R$ " valorReajuste + "\nnovo salario: R$ " + novoSalario); 
        
    }
}
