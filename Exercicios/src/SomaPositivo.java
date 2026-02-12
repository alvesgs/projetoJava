import java.util.Scanner;
 
public class SomaPositivo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num, soma = 0;
       
        System.out.print("Digite um número (negativo para sair): ");
        num = sc.nextInt();
 
        while (num >= 0) {
            soma = num + soma;
            // soma += num;
            System.out.print("Digite outro número: ");
            num = sc.nextInt();
        }
        System.out.println("Soma dos positivos: " + soma);
        sc.close();
    }
}
 