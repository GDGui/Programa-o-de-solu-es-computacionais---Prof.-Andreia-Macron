public class Funcionario {
   //Declarando atributos de acesso privado.. 
    private String nome; 
    private double salario;
    private String cargo; 
    //construtor para inicialização dos atributos 
    public Funcionario(String nome, double salario, String cargo) {
        this.nome = nome; 
        this.salario = salario;
        this.cargo = cargo;
    }
    //sobrecarga de construtor
    public Funcionario(String nome) {
        this.nome = nome; 
    }
    public Funcionario(String nome, String cargo) {
         this.nome = nome;
         this.cargo = cargo;
    }

    public Funcionario(String nome, double salario){
        this.nome = nome;
        this.salario = salario;

    }
    //métodos de acesso permitem consultar atributos
    public String getNome() {
        return nome; 
   }

    public double getSalario() {
        return salario; 
    }

    public String getCargo() {
        return cargo;
    }

    //Métodos modificadores: permitem alterar atributos(Como mudar o nome, salário etc.)
    public void setNome (String nome) {
        this.nome = nome; 
    }


    //Não é permitido baixar o salário.  
    public void setSalario(double salario) {
        if (salario > this.salario) {
            this.salario = salario;
            }
            this.salario = salario;
        }

    public void setCargo(String cargo){
        this.cargo = cargo;

    }

    //Representação textual do objeto
    @Override
    public String toString () {
        return "nome: " + nome + "\nsalario: " + salario + "\ncargo: " + cargo;   
    }


    //aumentar o salário: o método recebe um percentual e atualiza 
    //o salário de acordo com esse percentual, sem ultrapassar o teto de 3000
    public void aumentarSalario(double percentual) {
        
      double aumento = percentual * salario / 100;
      if (salario + aumento > 3000) {
        salario = 3000;
      } 
      else {
        salario = salario + aumento;
      }
    }
}
