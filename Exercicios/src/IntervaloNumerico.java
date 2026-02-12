import java.util.Scanner;

public class IntervaloNumerico {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicita o numero
        System.out.println("Digite um número: ");
        int numero = scanner.nextInt();

        if (numero >= 10 && numero <= 100){
            System.out.println("O numero " + numero + " está entre 10 e 100 ");
        }else {
            System.out.println("O número " + numero + " não está entre 10 e 100 ");
        }
        
        
       
        scanner.close();
    }
}
