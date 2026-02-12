import java.util.Scanner;

public class MaiorNumero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicita a primeiro nota
        System.out.println("Digite a primeiro numero: ");
        int numero1 = scanner.nextInt();
        
        // Solicita a segunda nota
        System.out.println("Digite o segundo numero: ");
        int numero2 = scanner.nextInt();
        
        if (numero1 > numero2) {
            System.out.println("O maior número é " + numero1);
        }else if (numero2 > numero1){
            System.out.println("O maior número é " + numero2);
        }
        else {
            System.out.println("Os dois numeros são iguais.");
        }
        
        scanner.close(); 
    }
}
