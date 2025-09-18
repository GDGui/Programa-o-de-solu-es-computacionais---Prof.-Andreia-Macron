// ler um valor positivo n ( validar)
// somar os pares de 0 a n 
// mostrar a soma
// exemplo: se n = 8, vai soma 0 + 2 + 4 + 6 + 8, mostrar 20.

import javax.swing.JOptionPane;

public class Exerciciolaco {
    public static void main(String[] args) {
        int numero1 = Integer.parseInt(JOptionPane.showInputDialog("Digite um valor: "));
        
        while (numero1 < 0){
           numero1 = Integer.parseInt(JOptionPane.showInputDialog("Digite novamente um numero positivo")); 
        }

        int soma = 0;
        for (int i=0; i<= numero1; i = i+2){
            soma = soma + i;
        }
         JOptionPane.showMessageDialog(null, "A soma é: " + soma);

    }

}