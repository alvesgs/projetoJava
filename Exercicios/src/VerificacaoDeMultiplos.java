import java.util.Scanner;

public class VerificacaoDeMultiplos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int numero = scanner.nextInt();
    
        if (numero % 3 == 0 || numero % 5 == 0) {
                
            // 3. Imprime o número encontrado
            System.out.print(numero + " é múltiplo de 3 ou 5.");
            }else{
                System.out.print(numero + " Não é multiplo de 3 ou 5.");
            }
        scanner.close();

    }

}

