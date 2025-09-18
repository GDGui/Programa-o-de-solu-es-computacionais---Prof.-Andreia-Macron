public class Carro {
    private String placa; 
    private int anoModelo;
    private String modelo; 
    private double velocidade;
    public Carro(String placa, int anoModelo, String modelo, double velocidade) {
        this.placa = placa;
        this.anoModelo = anoModelo;
        this.modelo = modelo; 
        this.velocidade = velocidade; 
    }

     public String getPlaca () {
        return placa; 
     }

     public void setPlaca(String Placa) {
        this.placa = Placa; 
     }

     public int getanoModelo(){
        return anoModelo;
     }

     public void setanoModelo(int anoModelo){
        this.anoModelo = anoModelo; 
     }

     public String getmodelo(){
        return modelo; 
     }

    public double getvelocidade(){
        return velocidade;
    }
    public void setvelocidade (double velocidade) {
        this.velocidade = velocidade; 
    }
     public void acelera (double aceleracao) {
        velocidade = velocidade + aceleracao; 
     }


}
