import javax.swing.JOptionPane;

public class TesteCarro {
    /**
     * @param args
     */
    public static void main(String[] args) {
       //Declarando variáveis C1 e C2 da classe Carro. 
        Carro c1; 
        Carro c2; 

        //Estamos instanciando o carro c1, invocando o seu construtor.
        c1 = new Carro("ABC-4242", 2015, "Honda Fit", 0);
        c2 = new Carro("GDN-2001", 2022, "Mercedes Benz S-500", 250);{

        // estamos exibindo o atributo placa, utilizando o método get (só consigo consultar pelo método get)
        System.out.println("Placa Original: " + c1.getPlaca()); 
        // Estamos alterando o atributo placa, utilizando o método set. 
        c1.setPlaca("Gas-2321");
        // Estamos exibindo a placa alterada, utilizando o get. 
        System.out.println("Placa alterada: " + c1.getPlaca());
        System.out.println("Ano Modelo: " + c1.getanoModelo()); 
        System.out.println("Modelo: " + c1.getmodelo()); 
        System.out.println("Velocidade Max: " + c1.getvelocidade());
        
        System.out.println("velocidade inicial do carro 1: " + c1.getvelocidade()); 
        c1.acelera(10);
        System.out.println("Velocidade Atual Carro 1: " + c1.getvelocidade());
        c1.acelera(20);
        System.out.println("Nova Velocidade Carro 1: " + c1.getvelocidade());

        String placa = JOptionPane.showInputDialog("Digite a placa do carro: ");
        int anoModelo = Integer.parseInt(JOptionPane.showInputDialog("Digite o ano do modelo: "));
        String modelo = JOptionPane.showInputDialog("Digite o modelo do carro"); 
        Double velocidade = Double.parseDouble(JOptionPane.showInputDialog("Digite a velocidade: ")); 

        c2 = new Carro(placa, anoModelo, modelo, velocidade);
            JOptionPane.showMessageDialog(null, "Olha o seu carro novo:\n" + "Placa: " + c2.getPlaca() + "\nAno: " + c2.getanoModelo() + "\nModelo: " +c2.getmodelo() + "\nVelocidade: " + c2.getvelocidade());
      }
  }      


}
