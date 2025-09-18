//ler um número inteiro, calcular e mostrar a sua tabuada. 

import java.util.Scanner;

public class Tabuada {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Por favor, digite um numero: ");
        int numero = scanner.nextInt();
        if (numero < 0) {
            System.out.println("Valor invalido");
        }
            else {
                for(int i=0; true; i++){
                    System.out.println(numero + " x " + i + " = " + numero*i);
        }
    }
    scanner.close();
}
}