import javax.swing.JOptionPane;

public class Empresa {
    public static void main (String[] args) {
        Funcionario funcionario1 = new Funcionario("Joao", 1000);
        Funcionario funcionario2 = new Funcionario("Maria");
        Funcionario funcionario3 = new Funcionario("Guilherme", "Professor");

        System.out.println("Nome do funcionario 1: " + funcionario1.getNome());
        System.out.println("Salario do funcionario 1: " + funcionario1.getSalario()); 

        System.out.println("Nome do Funcionario 2: " + funcionario2.getNome());
        System.out.println("Salario do Funcionario 2: " + funcionario2.getSalario());

        funcionario2.setSalario(1500);
        System.out.println("Novo salario do Funcionario 2: " + funcionario2.getSalario());

        System.out.println("Funcionario 1:\n" + funcionario1);
        System.out.println("Funcionario 2:\n" + funcionario2);

        double percentual = Double.parseDouble(JOptionPane.showInputDialog("Digite o percentual de aumento."));
    
        funcionario1.aumentarSalario(percentual);
        funcionario2.aumentarSalario(percentual);

        JOptionPane.showMessageDialog(null, funcionario1, "Atualizacao Funcionario 1", JOptionPane.INFORMATION_MESSAGE);
        JOptionPane.showMessageDialog(null, funcionario2, "Atualizacao Funcionario 2", JOptionPane.INFORMATION_MESSAGE);

        System.out.println("\n funcionario 3:\n" + funcionario3);
    }
    
    }

